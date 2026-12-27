package local.orbita.community;
import android.graphics.*;
import android.content.Context;
import android.util.Log;
import java.net.HttpURLConnection;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;

final class Artwork {
 static final int MB=1048576, LIMIT=36*MB, MAX=4*MB;
 private static final Object lock=new Object();
 private static final String ROOT="https://raw.githubusercontent.com/unrhndn/viewport-tv/v1.6.1/Source/assets/";
 final ThreadPoolExecutor worker=new ThreadPoolExecutor(1,1,0L,TimeUnit.MILLISECONDS,new ArrayBlockingQueue<Runnable>(1),new ThreadPoolExecutor.DiscardOldestPolicy());
 private final Context ctx;
 final Transport net;
 private final File dir;
 private final Set<String> builtin=new HashSet<>(),webp=new HashSet<>(),offline=new HashSet<>();
 Artwork(Context c,Transport t){
  ctx=c.getApplicationContext();net=t;dir=new File(ctx.getCacheDir(),"images2");dir.mkdirs();
  try{
   for(String name:ctx.getAssets().list("scene"))offline.add(name);
   for(String name:ctx.getAssets().list("marks"))builtin.add(name.substring(0,name.lastIndexOf('.')));
   BufferedReader r=new BufferedReader(new InputStreamReader(ctx.getAssets().open("wide.txt"),"UTF-8"));
   try{String line;while((line=r.readLine())!=null)webp.add(line);}finally{r.close();}
  }catch(Exception ignored){}
 }
 static Bitmap decode(BitmapFactory.Options o,InputStream stream,int width,int height,boolean background){
  if(o.outWidth<1||o.outHeight<1||o.outWidth>8192||o.outHeight>8192)return null;
  o.inJustDecodeBounds=false;o.inSampleSize=1;
  while(o.outWidth/o.inSampleSize>width||o.outHeight/o.inSampleSize>height)o.inSampleSize*=2;
  if(background)o.inPreferredConfig=Bitmap.Config.RGB_565;
  return BitmapFactory.decodeStream(stream,null,o);
 }
 Bitmap asset(String file,int w,int h,boolean background){
  BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;o.inScaled=false;
  try{
   try(InputStream in=ctx.getAssets().open(file)){BitmapFactory.decodeStream(in,null,o);}
   try(InputStream in=ctx.getAssets().open(file)){return decode(o,in,w,h,background);}
  }catch(IOException ignored){return null;}
 }
 private void trim(int reserve){
  File[] files=dir.listFiles();if(files==null)return;
  Arrays.sort(files,(a,b)->Long.compare(a.lastModified(),b.lastModified()));
  long bytes=reserve;
  for(File f:files)bytes+=f.length();
  for(File f:files)if(bytes>LIMIT){long n=f.length();if(f.delete())bytes-=n;}
  if(bytes>LIMIT)throw new IllegalStateException();
 }
 void clear(){synchronized(lock){trim(LIMIT);}}
 Bitmap remote(String url,boolean background)throws Exception{
  synchronized(lock){
   File cached=new File(dir,Transport.sha(url.getBytes("UTF-8")));
   if(!cached.exists()){
    int cap=background?MAX:512*1024;
    trim(cap);
    HttpURLConnection c=net.open(url,false,null);
    File tmp=new File(dir,"temp");
    try{
     try(InputStream in=c.getInputStream();OutputStream out=new FileOutputStream(tmp)){
      byte[] buf=new byte[32768];int size=0,n;
      while((n=in.read(buf))!=-1){
       if((size+=n)>cap||Thread.interrupted())throw new IOException();
       out.write(buf,0,n);
      }
     }
     if(!tmp.renameTo(cached))throw new IOException();
    }finally{c.disconnect();tmp.delete();}
   }
   cached.setLastModified(System.currentTimeMillis());
   BitmapFactory.Options opt=new BitmapFactory.Options();opt.inJustDecodeBounds=true;
   BitmapFactory.decodeFile(cached.getPath(),opt);
   try(InputStream in=new FileInputStream(cached)){
    Bitmap b=decode(opt,in,background?2048:160,background?1152:160,background);
    if(b==null)cached.delete();
    return b;
   }
  }
 }
 Bitmap load(String id,String icon){
  try{
   if(!builtin.contains(id))return icon.isEmpty()?null:remote(icon,false);
   String file=id+(webp.contains(id)?".webp":".jpg");
   if(offline.contains(file))return asset("scene/"+file,2048,1152,true);
   return remote(ROOT+"scene/"+file,true);
  }catch(Exception e){Log.w("EmberixTV","image "+e.getClass().getSimpleName());return null;}
 }
}