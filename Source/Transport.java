package local.orbita.community;
import android.content.Context;
import java.io.*;
import java.net.*;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.net.ssl.*;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

final class Transport {
 static final String DEFAULT="https://unrhndn.github.io/viewport-tv/catalog.json";
 private final Context ctx;
 private volatile SSLSocketFactory sockets;
 volatile String token;
 Transport(Context c,String key){ctx=c.getApplicationContext();token=key;}
 static String hash(byte[] bytes){
  StringBuilder b=new StringBuilder();
  for(byte v:bytes)b.append(Integer.toHexString((v&255)+256).substring(1));
  return b.toString();
 }
 static String sha(byte[] bytes)throws Exception{return hash(MessageDigest.getInstance("SHA-256").digest(bytes));}
 String mac(String msg)throws Exception{
  Mac m=Mac.getInstance("HmacSHA256");
  m.init(new SecretKeySpec(token.getBytes("UTF-8"),"HmacSHA256"));
  return hash(m.doFinal(msg.getBytes("UTF-8")));
 }
 private static X509TrustManager manager(KeyStore keys)throws Exception{
  TrustManagerFactory f=TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
  f.init(keys);
  for(TrustManager t:f.getTrustManagers())if(t instanceof X509TrustManager)return (X509TrustManager)t;
  throw new GeneralSecurityException();
 }
 private synchronized SSLSocketFactory tls()throws Exception{
  if(sockets!=null)return sockets;
  KeyStore roots=KeyStore.getInstance(KeyStore.getDefaultType());
  roots.load(null,null);
  for(int id:new int[]{R.raw.isrgx1,R.raw.isrgx2}){
   try(InputStream in=ctx.getResources().openRawResource(id)){
    X509Certificate c=(X509Certificate)CertificateFactory.getInstance("X.509").generateCertificate(in);
    c.verify(c.getPublicKey());roots.setCertificateEntry("root"+id,c);
   }
  }
  final X509TrustManager system=manager(null),extra=manager(roots);
  X509TrustManager trust=new X509TrustManager(){
   public void checkClientTrusted(X509Certificate[] chain,String auth)throws CertificateException{system.checkClientTrusted(chain,auth);}
   public void checkServerTrusted(X509Certificate[] chain,String auth)throws CertificateException{
    try{system.checkServerTrusted(chain,auth);}
    catch(CertificateException e){extra.checkServerTrusted(chain,auth);}
   }
   public X509Certificate[] getAcceptedIssuers(){
    X509Certificate[] a=system.getAcceptedIssuers(),b=extra.getAcceptedIssuers(),all=Arrays.copyOf(a,a.length+b.length);
    System.arraycopy(b,0,all,a.length,b.length);return all;
   }
  };
  SSLContext ssl=SSLContext.getInstance("TLS");
  ssl.init(null,new TrustManager[]{trust},null);
  return sockets=ssl.getSocketFactory();
 }
 static URL url(String value)throws Exception{
  URI uri=new URI(value);
  if(!"https".equalsIgnoreCase(uri.getScheme())||uri.getHost()==null||uri.getRawUserInfo()!=null||uri.getFragment()!=null||value.length()>8192)
   throw new MalformedURLException();
  return uri.toURL();
 }
 HttpURLConnection open(String address,boolean pc,String nonce)throws Exception{
  if(pc&&(!address.matches("catalog|[a-f0-9]{64}")||token.isEmpty()))throw new IOException();
  URL u=pc?new URL("http://127.0.0.1:38741/"+address):url(address);
  for(int n=0;n<6;n++){
   HttpURLConnection c=(HttpURLConnection)(pc?u.openConnection(Proxy.NO_PROXY):u.openConnection());
   try{
    c.setUseCaches(false);c.setConnectTimeout(pc?3500:9000);c.setReadTimeout(15000);c.setInstanceFollowRedirects(false);
    c.setRequestProperty("Accept-Encoding","identity");
    if(pc){
     c.setRequestProperty("X-Nonce",nonce);
     c.setRequestProperty("Authorization","Bearer "+mac(nonce+"/"+address));
    }else ((HttpsURLConnection)c).setSSLSocketFactory(tls());
    int code=c.getResponseCode();
    if(code==200)return c;
    if(pc||!(code==301||code==302||code==303||code==307||code==308))throw new IOException("HTTP "+code);
    u=url(new URL(u,c.getHeaderField("Location")).toString());
    c.disconnect();
   }catch(Exception e){c.disconnect();throw e;}
  }
  throw new IOException("redirect");
 }
 static String nonce(){return UUID.randomUUID().toString().replace("-","");}
 String catalog(String address,boolean pc)throws Exception{
  String n=nonce();
  HttpURLConnection c=open(address,pc,n);
  try(InputStream in=c.getInputStream();ByteArrayOutputStream out=new ByteArrayOutputStream()){
   byte[] buf=new byte[8192];int count;
   while((count=in.read(buf))!=-1){if(out.size()+count>2097152)throw new IOException();out.write(buf,0,count);}
   String body=out.toString("UTF-8");
   if(pc&&!mac(n+body).equals(c.getHeaderField("X-Signature")))throw new GeneralSecurityException();
   return body;
  }finally{c.disconnect();}
 }
}