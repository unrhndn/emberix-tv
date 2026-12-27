package local.orbita.community;
import android.os.Build;
import android.content.pm.*;
import java.io.*;
import java.util.*;
import org.json.*;
import java.util.zip.*;
import org.xmlpull.v1.XmlPullParser;
import android.content.res.XmlResourceParser;

final class Catalog {
 static String digest(String value)throws Exception{
  String hex=value.toLowerCase(Locale.US).replace(":","");
  if(!hex.matches("[a-f0-9]{64}"))throw new IOException("hash");
  return hex;
 }
 static String signer(PackageInfo info)throws Exception{
  if(info.signatures==null||info.signatures.length!=1)throw new IOException("signer");
  return Transport.sha(info.signatures[0].toByteArray());
 }
 static boolean abi(String a){
  if(a.equals("universal"))return true;
  if(a.equals("arm64"))a="arm64-v8a";
  return Arrays.asList(Build.SUPPORTED_ABIS).contains(a);
 }
 static JSONObject part(JSONObject json,boolean pc)throws Exception{
  String hash=digest(json.getString(pc?"sha":"sha256"));
  String uri=pc?hash:Transport.url(json.getString("apkUrl")).toString();
  long size=json.optLong("size",-1);
  if(size==0||size>256L*1024*1024)throw new IOException("size");
  return new JSONObject().put("sha",hash).put("url",uri).put("size",size);
 }
 static ArrayList<JSONObject> parse(String body,boolean pc,boolean tv)throws Exception{
  JSONArray array=body.trim().startsWith("[")?new JSONArray(body):new JSONObject(body).getJSONArray("apps");
  if(array.length()>500)throw new IOException("limit");
  ArrayList<JSONObject> out=new ArrayList<>();
  Set<String> unique=new HashSet<>();
  int invalid=0;
  for(int i=0;i<array.length();i++)try{
   JSONObject j=array.getJSONObject(i);
   String id=j.getString(pc?"id":"package");
   String title=j.getString(pc?"title":"name").trim();
   if(!id.matches("[a-zA-Z][a-zA-Z0-9_]*(\\.[A-Za-z0-9_]+)+")||id.length()>180||title.isEmpty()||title.length()>100)throw new IOException();
   if(!pc){
    if(j.getInt("minSdk")>Build.VERSION.SDK_INT||!abi(j.getString("abi"))||tv&&!j.optBoolean("leanback",true))continue;
    for(String key:new String[]{"sourceUrl","iconUrl"})if(!j.optString(key).isEmpty())Transport.url(j.getString(key));
   }
   JSONArray parts=new JSONArray();
   if(!pc)parts.put(part(j,false));
   JSONArray more=pc?j.getJSONArray("parts"):j.getJSONArray("splitApks");
   for(int n=0;n<more.length();n++)parts.put(part(more.getJSONObject(n),pc));
   if(parts.length()<1||parts.length()>32)throw new IOException();
   long total=0;boolean known=true;
   for(int k=0;k<parts.length();k++){
    long size=parts.getJSONObject(k).getLong("size");
    if(size<=0)known=false;else total+=size;
   }
   if(total>256L*1024*1024)throw new IOException();
   JSONObject d=new JSONObject().put("id",id).put("title",title).put("parts",parts).put("pc",pc)
    .put("cert",digest(j.getString(pc?"cert":"signatureSha256"))).put("total",known?total:-1)
    .put("version",j.getString("version")).put("code",j.optInt(pc?"code":"versionCode",-1))
    .put("description",j.optString("description")).put("descriptionRu",j.optString("descriptionRu"))
    .put("sourceUrl",j.optString("sourceUrl")).put("iconUrl",j.optString("iconUrl"));
   if(unique.add(id))out.add(d);
  }catch(Exception bad){invalid++;}
  if(invalid>0&&out.isEmpty())throw new IOException("JSON");
  return out;
 }
 static boolean hasLeanback(PackageManager pm,PackageInfo archive)throws Exception{
  try(XmlResourceParser xml=pm.getResourcesForApplication(archive.applicationInfo).getAssets().openXmlResourceParser("AndroidManifest.xml")){
   int event;boolean activity=false,filter=false,main=false,tv=false;
   while((event=xml.next())!=XmlPullParser.END_DOCUMENT){
    if(event==XmlPullParser.START_TAG){
     String name=xml.getName();
     if(name.equals("activity")||name.equals("activity-alias"))activity=true;
     if(activity&&name.equals("intent-filter")){filter=true;main=tv=false;}
     if(filter){
      String v=xml.getAttributeValue("http://schemas.android.com/apk/res/android","name");
      if(name.equals("action")&&"android.intent.action.MAIN".equals(v))main=true;
      if(name.equals("category")&&"android.intent.category.LEANBACK_LAUNCHER".equals(v))tv=true;
      if(main&&tv)return true;
     }
    }else if(event==XmlPullParser.END_TAG){
     if("intent-filter".equals(xml.getName()))filter=false;
     if("activity".equals(xml.getName())||"activity-alias".equals(xml.getName()))activity=false;
    }
   }
  }
  return false;
 }
 static void nativeCode(File file)throws Exception{
  try(ZipFile z=new ZipFile(file)){
   boolean nativeLib=false;
   Enumeration<? extends ZipEntry> it=z.entries();
   while(it.hasMoreElements()){
    String n=it.nextElement().getName();
    if(n.startsWith("lib/")&&n.endsWith(".so")){
     nativeLib=true;if(abi(n.split("/")[1]))return;
    }
   }
   if(nativeLib)throw new IOException("ABI");
  }
 }
 static void inspect(PackageManager pm,File base,JSONObject d,boolean tv,boolean install)throws Exception{
  PackageInfo a=pm.getPackageArchiveInfo(base.getPath(),PackageManager.GET_SIGNATURES);
  if(a==null||!a.packageName.equals(d.getString("id"))||!d.getString("cert").equals(signer(a))||
    (d.optInt("code")>0&&d.getInt("code")!=a.versionCode)||!d.getString("version").equals(a.versionName))
    throw new IOException("identity");
  if(Build.VERSION.SDK_INT>=24&&a.applicationInfo.minSdkVersion>Build.VERSION.SDK_INT)throw new IOException("minSdk");
  a.applicationInfo.sourceDir=a.applicationInfo.publicSourceDir=base.getPath();
  if(tv&&!hasLeanback(pm,a))throw new IOException("LEANBACK_LAUNCHER");
  try{
   PackageInfo old=pm.getPackageInfo(a.packageName,PackageManager.GET_SIGNATURES);
   if(!signer(old).equals(signer(a))||install&&old.versionCode>=a.versionCode)throw new IOException("update");
  }catch(PackageManager.NameNotFoundException fresh){}
 }
}