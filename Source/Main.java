package local.orbita.community;
import android.app.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.*;
import android.view.*;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import java.io.*;
import java.net.*;
import java.security.MessageDigest;
import java.util.*;
import org.json.*;

public class Main extends Activity {
 static final String[] IDS={"com.google.android.youtube.tv","rtb.mobile.android","com.vk.tv","com.happproxy","mobi.zona.tvlite"};
 static final String[] NAMES={"YouTube","RUTUBE","VK Видео","Happ","Zona TV"};
 static final String NETFLIX="com.netflix.ninja";
 static final String[][] PLAY={
 {"Netflix|com.netflix.ninja","Prime Video|com.amazon.amazonvideo.livingroom","Disney+|com.disney.disneyplus","HBO Max|com.wbd.stream","Apple TV|com.apple.atve.androidtv.appletv"},
 {"Кинопоиск|ru.kinopoisk.tv","Иви|ru.ivi.client","Okko|ru.more.play","PREMIER|gpm.tnt_premier","Wink|ru.rt.video.app.tv"},
 {"START|ru.start.androidmobile","KION|ru.mts.mtstv","Амедиатека|ru.amediateka","viju|com.viju","Paramount+|com.cbs.ott"},
 {"Crunchyroll|com.crunchyroll.crunchyroid","Tubi|com.tubitv","Pluto TV|tv.pluto.android","Haystack News|com.haystack.android"},
 {"Триколор|com.gsgroup.tricoloronline","24ТВ|ag.tv.a24h","Смотрёшка|tv.lfstrm.smotreshka","Лайм HD TV|tv.limehd.stb","Movix|com.ertelecom.domrutvstb"},
 {"Матч здесь!|com.match.club","Twitch|tv.twitch.android.app","VK Play ТВ|games.my.cloud.tv","Red Bull TV|com.nousguide.android.rbtv"},
 {"Смотрим|com.vgtrk.smotrim","СТС|com.ctcmediagroup.ctc","Звук|com.zvuk.tvandroid","Spotify|com.spotify.tv.android","YouTube Music|com.google.android.youtube.tvmusic"},
 {"VLC|org.videolan.vlc","Kodi|org.xbmc.kodi","Jellyfin|org.jellyfin.androidtv","Plex|com.plexapp.android","MX Player|com.mxtech.videoplayer.ad"},
 {"Stremio|com.stremio.one","Castify|com.castify.tv","TED TV|com.ted.android.tv","Aerial Views|com.neilturner.aerialviews"},
 {"Яндекс Браузер|com.yandex.browser.tv","TV Bro|com.phlox.tvwebbrowser","X-plore|com.lonelycatgames.Xplore","Send Files to TV|com.yablio.sendfilestotv"},
 {"YouTube · Android|com.google.android.youtube", "YouTube Kids|com.google.android.apps.youtube.kids", "YouTube Music · Android|com.google.android.apps.youtube.music", "YouTube TV|com.google.android.apps.youtube.unplugged", "Dailymotion Social Video App|com.dailymotion.dailymotion"},
 {"Vimeo|com.vimeo.android.videoapp", "Google TV|com.google.android.videos", "Google TV Home|com.google.android.apps.tv.launcherx", "Netflix · Android|com.netflix.mediaclient", "Prime Video · Android|com.amazon.avod.thirdpartyclient"},
 {"Spotify · Android|com.spotify.music", "SoundCloud|com.soundcloud.android", "Deezer|deezer.android.app", "Apple Music|com.apple.android.music", "Amazon Music|com.amazon.mp3"},
 {"Shazam|com.shazam.android", "Bandcamp|com.bandcamp.android", "TIDAL Music|com.aspiro.tidal", "TuneIn Radio|tunein.player", "Radio FM|com.radio.fmradio"},
 {"Pandora|com.pandora.android", "Audible|com.audible.application", "AntennaPod|de.danoeh.antennapod"},
 {"Jellyfin · Android|org.jellyfin.mobile", "BubbleUPnP for DLNA/Chromecast|com.bubblesoft.android.bubbleupnp", "NOVA Video Player|org.courville.nova", "KMPlayer|com.kmplayer", "Google Home|com.google.android.apps.chromecast.app"},
 {"foobar2000|com.foobar2000.foobar2000", "Poweramp Music Player|com.maxmpz.audioplayer"},
 {"Google Chrome|com.android.chrome", "Firefox Fast & Private Browser|org.mozilla.firefox", "Firefox Focus|org.mozilla.focus", "Microsoft Edge|com.microsoft.emmx", "Opera|com.opera.browser"},
 {"Opera Mini|com.opera.mini.native", "Brave Private Web Browser|com.brave.browser", "DuckDuckGo|com.duckduckgo.mobile.android", "Yandex Browser with Alice AI|com.yandex.browser", "Samsung Browser|com.sec.android.app.sbrowser"},
 {"Files by Google|com.google.android.apps.nbu.files", "Google Drive|com.google.android.apps.docs", "Dropbox|com.dropbox.android", "Microsoft OneDrive|com.microsoft.skydrive", "Total Commander|com.ghisler.android.TotalCommander"},
 {"RAR|com.rarlab.rar", "ZArchiver|ru.zdevs.zarchiver", "Solid Explorer File Manager|pl.solidexplorer2", "File Manager|com.alphainventor.filemanager", "Nextcloud|com.nextcloud.client"},
 {"Microsoft SwiftKey AI Keyboard|com.touchtype.swiftkey"},
 {"Telegram|org.telegram.messenger", "WhatsApp|com.whatsapp", "Signal Private Messenger|org.thoughtcrime.securesms", "Discord|com.discord", "Rakuten Viber Messenger|com.viber.voip"},
 {"Gmail|com.google.android.gm", "Google Meet|com.google.android.apps.tachyon", "Zoom Workplace|us.zoom.videomeetings", "Microsoft Teams|com.microsoft.teams", "Microsoft Outlook|com.microsoft.office.outlook"},
 {"VK|com.vkontakte.android"},
 {"Wikipedia|org.wikipedia", "Duolingo|com.duolingo", "Amazon Kindle|com.amazon.kindle", "Khan Academy|org.khanacademy.android", "Google Translate|com.google.android.apps.translate"},
 {"Acrobat Reader|com.adobe.reader", "ReadEra|org.readera", "Google Classroom|com.google.android.apps.classroom"},
 {"Google Maps|com.google.android.apps.maps", "Google Earth|com.google.earth", "Yandex Maps and Navigator|ru.yandex.yandexmaps", "Yandex Navigator|ru.yandex.yandexnavi", "2GIS|ru.dublgis.dgismobile"},
 {"OsmAnd|net.osmand", "Waze Navigation & Live Traffic|com.waze", "MAPS.ME|com.mapswithme.maps.pro", "Organic Maps・Offline Map & GPS|app.organicmaps"},
 {"Google Photos|com.google.android.apps.photos", "Snapseed|com.niksoftware.snapseed", "Canva|com.canva.editor", "Lightroom Photo Editor & Video|com.adobe.lrmobile", "Krita|org.krita"},
 {"Picsart AI Photo Editor|com.picsart.studio", "YouTube Studio|com.google.android.apps.youtube.creator", "Photoshop Express Photo Editor|com.adobe.psmobile"},
 {"Google Keep|com.google.android.keep", "Google Calendar|com.google.android.calendar", "Google Docs|com.google.android.apps.docs.editors.docs", "Google Sheets|com.google.android.apps.docs.editors.sheets", "Google Slides|com.google.android.apps.docs.editors.slides"},
 {"Microsoft Word|com.microsoft.office.word", "Microsoft Excel|com.microsoft.office.excel", "Microsoft PowerPoint|com.microsoft.office.powerpoint", "Microsoft OneNote|com.microsoft.office.onenote", "Notion|notion.id"},
 {"Obsidian|md.obsidian"},
 {"Calculator|com.google.android.calculator", "Clock|com.google.android.deskclock", "Gboard|com.google.android.inputmethod.latin", "Voice Access|com.google.android.apps.accessibility.voiceaccess", "Android Accessibility Suite|com.google.android.marvin.talkback"},
 {"AIDA64|com.finalwire.aida64", "CPU-Z|com.cpuid.cpu_z", "Google Authenticator|com.google.android.apps.authenticator2"},
 {"Minecraft|com.mojang.minecraftpe", "Roblox|com.roblox.client", "Candy Crush Saga|com.king.candycrushsaga", "Temple Run 2|com.imangi.templerun2", "Subway Surfers|com.kiloo.subwaysurf"},
 {"Chess|com.chess"}};

 String[] groups,menu;
 final ArrayList<Item> built=new ArrayList<>(),remote=new ArrayList<>(),pc=new ArrayList<>(),items=new ArrayList<>();
 final HashSet<String> known=new HashSet<>();
 int tab=0,pos=0,seq,lastTab;
 boolean menuFocus=true,tv,loading,offlineArt;
 String status="",query="";
 Transport net;
 Artwork art;
 PackageManager pm;
 Screen screen;
 SharedPreferences prefs;
 ListView list;
 LinearLayout mobile;
 TextView notice;
 ProgressDialog progress;
 volatile boolean cancel;
 final java.util.concurrent.ThreadPoolExecutor tasks=new java.util.concurrent.ThreadPoolExecutor(1,1,0L,java.util.concurrent.TimeUnit.MILLISECONDS,new java.util.concurrent.ArrayBlockingQueue<Runnable>(1));
 final int[] settings={R.string.source,R.string.refresh,R.string.reset,R.string.clear,R.string.search};
 String t(int id){return getString(id);}
 class Item {
  final String id,title,group;
  final JSONObject data;
  final int action;
  Item(String i,String n,String g,JSONObject d){id=i;title=n;group=g;data=d;action=0;}
  Item(int a){action=a;title=t(a);id="";group=t(R.string.settings);data=null;}
  boolean installed(){return known.contains(id);}
  String description(){
   if(action==R.string.source)return address();
   if(action!=0)return t(R.string.settings_tip);
   if(data!=null){
    String text=data.optString("description");
    if(Locale.getDefault().getLanguage().equals("ru"))text=data.optString("descriptionRu",text);
    if(text.isEmpty())text=group;
    return data.optString("version")+"   ·   "+text;
   }
   return group;
  }
 }
 String address(){return prefs.getString("catalog2",Transport.DEFAULT);}
 String provider(){return t(address().equals(Transport.DEFAULT)?R.string.official:R.string.custom);}
 String join(String name,String desc){return name+"  ·  "+desc;}
 void say(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
 protected void onCreate(Bundle state){
  super.onCreate(state);
  prefs=getPreferences(0);pm=getPackageManager();
  // Only migrate explicitly saved official links. Preserve third-party catalogs.
  String previous=prefs.getString("catalog2","");
  if("https://unrhndn.github.io/viewport-tv/catalog.json".equals(previous)||
     "https://raw.githubusercontent.com/unrhndn/viewport-tv/main/docs/catalog.json".equals(previous)){
   prefs.edit().remove("catalog2").apply();
  }
  tv=pm.hasSystemFeature("android.software.leanback")||pm.hasSystemFeature("android.hardware.type.television")||
    (getResources().getConfiguration().uiMode&15)==4;
  net=new Transport(this,prefs.getString("pair",""));art=new Artwork(this,net);
  try{offlineArt=getAssets().list("scene").length>0;}catch(Exception ignored){}
  groups=getResources().getStringArray(R.array.groups);
  menu=new String[]{t(R.string.home),t(R.string.catalog),t(R.string.pc),t(R.string.installed),t(R.string.settings)};
  for(int i=0;i<IDS.length;i++)built.add(new Item(IDS[i],NAMES[i],t(R.string.home),null));
  for(int i=0;i<PLAY.length;i++)for(String pair:PLAY[i]){
   int bar=pair.indexOf('|');built.add(new Item(pair.substring(bar+1),pair.substring(0,bar),groups[i],null));
  }
  screen=new Screen();
  if(tv)setContentView(screen);else buildMobile();
  tab=state==null?0:state.getInt("tab");pos=state==null?0:state.getInt("pos");
  pair(getIntent());
 }
 void pair(Intent intent){
  String k=intent.getStringExtra("pair");
  if(net.token.isEmpty()&&k!=null&&k.matches("[0-9a-f]{64}")){
   new AlertDialog.Builder(this).setTitle(R.string.pair).setMessage(R.string.pair_hint)
   .setNegativeButton(android.R.string.cancel,null).setPositiveButton(R.string.connect,(d,w)->{
    net.token=k;prefs.edit().putString("pair",k).apply();select(2);
   }).show();
  }
 }
 protected void onNewIntent(Intent intent){super.onNewIntent(intent);pair(intent);}
 protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);b.putInt("tab",tab);b.putInt("pos",pos);}
 final ArrayList<Item> installed=new ArrayList<>();
 protected void onResume(){
  super.onResume();known.clear();installed.clear();
  Intent filter=new Intent(Intent.ACTION_MAIN).addCategory(tv?Intent.CATEGORY_LEANBACK_LAUNCHER:Intent.CATEGORY_LAUNCHER);
  for(ResolveInfo r:pm.queryIntentActivities(filter,0)){
   String id=r.activityInfo.packageName;
   if(!id.equals(getPackageName())&&known.add(id))installed.add(new Item(id,r.loadLabel(pm).toString(),t(R.string.installed),null));
  }
  Collections.sort(installed,(a,b)->a.title.compareToIgnoreCase(b.title));
  rebuild();
  if(tab==1||tab==2)reload();
 }
 protected void onDestroy(){
  cancel=true;seq++;tasks.shutdownNow();art.worker.shutdownNow();
  if(progress!=null)progress.dismiss();
  if(screen!=null)screen.release();
  super.onDestroy();
 }
 public void onTrimMemory(int level){
  super.onTrimMemory(level);
  if(screen!=null&&level>=TRIM_MEMORY_RUNNING_LOW){screen.cards.evictAll();screen.smallIcons.evictAll();
   if(level>=TRIM_MEMORY_UI_HIDDEN){screen.photo=null;screen.wanted="";}}
 }
 Item current(){return items.isEmpty()?null:items.get(pos);}
 void rebuild(){
  String keep=current()==null?null:current().id;
  items.clear();
  if(tab==0){
   for(Item i:built)if(items.size()<5||i.installed())items.add(i);
  }else if(tab==1){
   items.addAll(remote);
   Set<String> direct=new HashSet<>();
   for(Item i:remote)direct.add(i.id);
   for(Item i:built)if(!direct.contains(i.id))items.add(new Item(i.id,i.title,join(t(R.string.store),i.group),null));
  }else if(tab==2)items.addAll(pc);
  else if(tab==3)items.addAll(installed);
  else for(int id:settings)items.add(new Item(id));
  if(!query.isEmpty()){
   Iterator<Item> it=items.iterator();
   while(it.hasNext()){
    Item i=it.next();
    if(!(i.title+" "+i.group+" "+i.id).toLowerCase(Locale.ROOT).contains(query))it.remove();
   }
  }
  if(!menuFocus&&keep!=null&&!keep.isEmpty())for(int j=0;j<items.size();j++)if(items.get(j).id.equals(keep)){pos=j;break;}
  pos=Math.min(pos,Math.max(0,items.size()-1));redraw();
 }
 void select(int index){
  seq++;tab=index;items.clear();pos=0;query="";status="";loading=false;menuFocus=true;
  rebuild();if(tab==1||tab==2)reload();
  if(!tv)list.setSelection(0);
 }
 void reload(){
  boolean local=tab==2;
  if(local&&net.token.isEmpty()){status=t(R.string.setup);redraw();return;}
  final int request=++seq;
  final String url=local?"catalog":address();
  loading=true;status=t(R.string.loading);redraw();
  tasks.getQueue().clear();
  tasks.execute(()->{
   ArrayList<JSONObject> result=null;int problem=local?R.string.offline:R.string.network;
   try{
    String body=net.catalog(url,local);
    problem=R.string.bad_json;result=Catalog.parse(body,local,tv);
    Log.i("EmberixTV",(local?"PC":"HTTPS")+" entries="+result.size()+" api="+Build.VERSION.SDK_INT);
   }catch(Exception e){
    if(e instanceof javax.net.ssl.SSLException)problem=R.string.tls;
    Log.w("EmberixTV","source "+e.getClass().getSimpleName());
   }
   final ArrayList<JSONObject> rows=result;final int error=problem;
   runOnUiThread(()->{
    if(request!=seq||isDestroyed())return;
    ArrayList<Item> target=local?pc:remote;target.clear();loading=false;
    String label=local?t(R.string.pc_apps):provider();
    if(rows!=null)for(JSONObject d:rows)target.add(new Item(d.optString("id"),d.optString("title"),label,d));
    status=rows==null?t(error):target.isEmpty()?t(R.string.empty):(local?t(R.string.connected):label)+"  ·  "+target.size();
    if(menuFocus||pos==0&&target.size()>0&&current()!=null&&current().data==null){
     pos=0;items.clear();
    }
    rebuild();
   });
  });
 }
 void redraw(){
  if(tv){screen.invalidate();screen.setContentDescription(menu[tab]+" "+(current()==null?status:current().title));}
  else if(list!=null){
   notice.setText(menu[tab]+"   "+(items.isEmpty()&&!query.isEmpty()?t(R.string.empty_find):status));
   ((BaseAdapter)list.getAdapter()).notifyDataSetChanged();
   for(int j=0;j<menu.length;j++)((Button)mobile.getChildAt(j)).setTextColor(j==tab?0xffc4aaff:0xffadaeb9);
  }
  Log.i("EmberixTV","tab="+tab+" focus="+(menuFocus?"menu":"tile")+" pos="+pos+" total="+items.size());
 }
 void input(boolean link){
  EditText field=new EditText(this);field.setSingleLine();
  field.setInputType(android.text.InputType.TYPE_CLASS_TEXT|(link?android.text.InputType.TYPE_TEXT_VARIATION_URI:0));
  field.setText(link?address():query);field.selectAll();
  AlertDialog.Builder dialog=new AlertDialog.Builder(this).setTitle(link?R.string.source:R.string.search).setView(field);
  if(link)dialog.setMessage(R.string.url_hint);
  AlertDialog d=dialog.setNegativeButton(android.R.string.cancel,null).setPositiveButton(link?R.string.save:R.string.search,null).show();
  d.getButton(-1).setOnClickListener(v->{
   String text=field.getText().toString().trim();
   if(link){
    try{Transport.url(text);}catch(Exception ex){field.setError(t(R.string.invalid));return;}
    prefs.edit().putString("catalog2",text).apply();remote.clear();select(1);
   }else{
    if(tab==4||tab==0)select(1);
    query=text.toLowerCase(Locale.ROOT);pos=0;items.clear();menuFocus=false;rebuild();
   }
   d.dismiss();
  });
 }
 void setting(int a){
  if(a==R.string.source)input(true);
  else if(a==R.string.reset){prefs.edit().remove("catalog2").apply();remote.clear();select(1);}
  else if(a==R.string.refresh)select(1);
  else if(a==R.string.search)input(false);
  else {
   screen.release();
   new Thread(()->{
    try{art.clear();runOnUiThread(()->say(t(R.string.cleared)));}
    catch(IllegalStateException e){runOnUiThread(()->say(t(R.string.clear_error)));}
   }).start();
  }
 }
 void launch(Item i){
  Intent a=tv?pm.getLeanbackLaunchIntentForPackage(i.id):pm.getLaunchIntentForPackage(i.id);
  try{if(a!=null){startActivity(a);return;}}catch(Exception ignored){}
  say(t(R.string.unable));
 }
 void web(String url){
  try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(url)));}catch(Exception e){say(t(R.string.unable));}
 }
 void market(Item i){
  try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("market://details?id="+i.id)).setPackage("com.android.vending"));}
  catch(Exception e){web("https://play.google.com/store/apps/details?id="+i.id);}
 }
 void choose(Item i){
  if(i==null){if(!query.isEmpty())input(false);else if(tab==1||tab==2)reload();return;}
  if(i.action!=0){setting(i.action);return;}
  if(i.data==null){
   if(i.id.equals(IDS[0])||i.id.equals("com.google.android.youtube")){
    new AlertDialog.Builder(this).setTitle(i.title).setItems(new String[]{t(i.installed()?R.string.open:R.string.store),t(R.string.web)},(d,n)->{
     if(n==1)web("https://m.youtube.com/");else if(i.installed())launch(i);else market(i);
    }).show();
   }else if(i.installed())launch(i);else market(i);
   return;
  }
  JSONObject data=i.data;
  ArrayList<Integer> actions=new ArrayList<>();
  if(i.installed())actions.add(R.string.open);
  try{
   PackageInfo prior=pm.getPackageInfo(i.id,PackageManager.GET_SIGNATURES);
   if(!Catalog.signer(prior).equals(data.optString("cert"))){say(t(R.string.signature));return;}
   if(data.optInt("code")<0||data.optInt("code")>prior.versionCode)actions.add(R.string.update);
  }catch(PackageManager.NameNotFoundException missing){actions.add(R.string.install);}
  catch(Exception e){say(t(R.string.signature));return;}
  actions.add(R.string.verify);
  if(!data.optString("sourceUrl").isEmpty())actions.add(R.string.publisher);
  actions.add(R.string.refresh);
  String[] labels=new String[actions.size()];for(int a=0;a<labels.length;a++)labels[a]=t(actions.get(a));
  new AlertDialog.Builder(this).setTitle(join(i.title,data.optString("version"))).setItems(labels,(dlg,n)->{
   int a=actions.get(n);
   if(a==R.string.open)launch(i);
   else if(a==R.string.publisher)web(data.optString("sourceUrl"));
   else if(a==R.string.refresh)reload();
   else if(a==R.string.verify)transfer(i,false);
   else new AlertDialog.Builder(this).setTitle(join(t(a),i.title)).setMessage(i.id+"\n"+(data.optBoolean("pc")?t(R.string.pc):Uri.parse(data.optJSONArray("parts").optJSONObject(0).optString("url")).getHost())+"\n"+t(R.string.warning))
      .setNegativeButton(android.R.string.cancel,null).setPositiveButton(R.string.download,(d,w)->transfer(i,true)).show();
  }).show();
 }
 public void onBackPressed(){
  if(!query.isEmpty()){query="";pos=0;rebuild();}
  else if(!menuFocus&&tv){menuFocus=true;redraw();}
  else if(tab!=0)select(0);else finish();
 }
 public boolean onKeyDown(int key,KeyEvent e){
  if(key==KeyEvent.KEYCODE_SEARCH){if(e.getRepeatCount()==0)input(false);return true;}
  if(!tv)return super.onKeyDown(key,e);
  if(key==KeyEvent.KEYCODE_MENU){menuFocus=true;redraw();return true;}
  if(key>=8&&key<=12){select(key-8);return true;}
  if(key==23||key==66){
   if(e.getRepeatCount()>0)return true;
   if(menuFocus&&!items.isEmpty()){menuFocus=false;redraw();}
   else choose(current());
   return true;
  }
  if(key<19||key>22)return super.onKeyDown(key,e);
  if(menuFocus){
   if(key==21||key==22){select((tab+(key==21?4:1))%5);return true;}
   if(key==20&&!items.isEmpty())menuFocus=false;
  }else{
   int stride=tab==4?1:5;
   if(key==19){if(pos<stride||tab==0)menuFocus=true;else pos-=stride;}
   if(key==20&&tab!=0&&pos/stride+1<=(items.size()-1)/stride)pos=Math.min(items.size()-1,pos+stride);
   if(key==22&&pos+1<items.size())pos++;
   if(key==21){if(pos==0)menuFocus=true;else pos--;}
  }
  redraw();return true;
 }
 void transfer(Item item,boolean install){
  if(progress!=null)return;
  JSONObject data=item.data;
  long total=data.optLong("total",-1);
  if(total>0&&getCacheDir().getUsableSpace()<total*2+48L*1048576){say(t(R.string.low));return;}
  cancel=false;
  final ProgressDialog dialog=new ProgressDialog(this);progress=dialog;
  dialog.setTitle(join(t(install?R.string.download:R.string.verify),item.title));
  dialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);dialog.setIndeterminate(total<=0);dialog.setMax(100);
  dialog.setCanceledOnTouchOutside(false);dialog.setOnCancelListener(d->cancel=true);dialog.show();
  new Thread(()->{
   int error=R.string.failed;
   PackageInstaller installer=pm.getPackageInstaller();
   int sid=-1;boolean committed=false;File temp=null;
   try{
    JSONArray parts=data.getJSONArray("parts");
    long received=0;int last=-1;
    PackageInstaller.SessionParams params=new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
    params.setAppPackageName(item.id);if(total>0)params.setSize(total);
    sid=installer.createSession(params);
    try(PackageInstaller.Session session=installer.openSession(sid)){
     byte[] buf=new byte[65536];
     for(int k=0;k<parts.length();k++){
      JSONObject part=parts.getJSONObject(k);
      String hash=part.getString("sha");long expected=part.getLong("size");
      error=data.optBoolean("pc")?R.string.offline:R.string.network;
      if(cancel)throw new InterruptedIOException();
      HttpURLConnection c=net.open(part.getString("url"),data.optBoolean("pc"),Transport.nonce());
      temp=File.createTempFile("check-",".apk",getCacheDir());
      MessageDigest md=MessageDigest.getInstance("SHA-256");long bytes=0;
      try(InputStream in=c.getInputStream();FileOutputStream out=new FileOutputStream(temp)){
       int n;
       while((n=in.read(buf))!=-1){
        if(cancel)throw new InterruptedIOException();
        received+=n;bytes+=n;
        if(received>256L*1048576||expected>0&&bytes>expected)throw new IOException("size");
        if((bytes/1048576)!=(bytes-n)/1048576&&getCacheDir().getUsableSpace()<bytes+32L*1048576){error=R.string.low;throw new IOException("disk");}
        md.update(buf,0,n);out.write(buf,0,n);
        if(total>0){
         final int percent=(int)(received*100/total);
         if(percent!=last){last=percent;runOnUiThread(()->dialog.setProgress(percent));}
        }
       }
      }finally{c.disconnect();}
      error=R.string.verifyfail;
      if(expected>0&&bytes!=expected||!hash.equals(Transport.hash(md.digest())))throw new IOException("SHA256");
      Catalog.nativeCode(temp);
      if(k==0)Catalog.inspect(pm,temp,data,tv,install);
      String filename=k==0?"base.apk":"split"+k+".apk";
      try(InputStream in=new FileInputStream(temp);OutputStream out=session.openWrite(filename,0,bytes)){
       int n;while((n=in.read(buf))!=-1){if(cancel)throw new InterruptedIOException();out.write(buf,0,n);}
       session.fsync(out);
      }
      if(!temp.delete())throw new IOException("storage");temp=null;
     }
     if(cancel||isDestroyed()||session.getNames().length!=parts.length())throw new IOException("parts");
     Log.i("EmberixTV","verified "+item.id+" bytes="+received+" parts="+parts.length()+" install="+install);
     if(install){
      error=R.string.session;
      PendingIntent callback=PendingIntent.getActivity(this,sid,new Intent(this,Result.class),PendingIntent.FLAG_UPDATE_CURRENT);
      session.commit(callback.getIntentSender());committed=true;
     }else runOnUiThread(()->say(t(R.string.verified)));
    }
   }catch(Exception e){
    Log.w("EmberixTV","download "+e.getClass().getSimpleName()+" stage="+error+" leanback="+"LEANBACK_LAUNCHER".equals(e.getMessage()));
    final int msg=e instanceof javax.net.ssl.SSLException?R.string.tls:"LEANBACK_LAUNCHER".equals(e.getMessage())?R.string.nolean:error;
    if(!cancel)runOnUiThread(()->say(t(msg)));
   }finally{
    if(temp!=null)temp.delete();
    if(sid>=0&&!committed)try{installer.abandonSession(sid);}catch(Exception ignored){}
    runOnUiThread(()->{if(!isDestroyed())dialog.dismiss();progress=null;});
   }
  }).start();
 }
 int dp(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 TextView label(float size,int color){
  TextView v=new TextView(this);v.setTextSize(size);v.setTextColor(color);v.setPadding(dp(12),dp(6),dp(12),dp(6));return v;
 }
 void buildMobile(){
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(0xff0b0a13);
  TextView brand=label(26,0xffdcccff);brand.setText(R.string.app_name);root.addView(brand);
  HorizontalScrollView rail=new HorizontalScrollView(this);mobile=new LinearLayout(this);
  for(int k=0;k<menu.length;k++){
   Button button=new Button(this);button.setText(menu[k]);button.setAllCaps(false);final int id=k;
   button.setOnClickListener(v->select(id));mobile.addView(button);
  }
  rail.addView(mobile);root.addView(rail);
  notice=label(15,0xffb4b4c5);root.addView(notice);
  list=new ListView(this);list.setSelector(0xff45386a);
  list.setAdapter(new BaseAdapter(){
   public int getCount(){return items.size();}
   public Item getItem(int i){return items.get(i);}
   public long getItemId(int i){return i;}
   public View getView(int i,View old,ViewGroup parent){
    LinearLayout row=(LinearLayout)old;
    if(row==null){
     row=new LinearLayout(Main.this);row.setPadding(dp(12),dp(6),dp(8),dp(6));row.setGravity(Gravity.CENTER_VERTICAL);
     row.addView(new ImageView(Main.this),dp(44),dp(44));row.addView(label(16,0xffdeddea),new LinearLayout.LayoutParams(0,-2,1));
    }
    Item it=getItem(i);ImageView image=(ImageView)row.getChildAt(0);image.setImageBitmap(screen.smallIcon(it.id));
    image.setVisibility(it.action==0?View.VISIBLE:View.GONE);
    ((TextView)row.getChildAt(1)).setText(it.title+(it.action!=0?"":"\n"+it.description()));
    return row;
   }
  });
  list.setOnItemClickListener((l,v,n,id)->{pos=n;choose(current());});
  root.addView(list,new LinearLayout.LayoutParams(-1,0,1));
  LinearLayout actions=new LinearLayout(this);
  for(int a:new int[]{R.string.search,R.string.refresh}){
   Button b=new Button(this);b.setText(a);b.setOnClickListener(v->{if(a==R.string.search)input(false);else if(tab==2)reload();else select(1);});
   actions.addView(b,new LinearLayout.LayoutParams(0,-2,1));
  }
  root.addView(actions);setContentView(root);
 }
 class Screen extends View{
  final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG|Paint.DITHER_FLAG);
  final Typeface medium=Typeface.create("sans-serif-medium",0);
  final int white=0xffe0def0,muted=0xffc0c8d5,ink=0xff090a12,highlight=0xffb69bff;

  final android.util.LruCache<String,Bitmap> cards=new android.util.LruCache<String,Bitmap>(3*1048576){
   protected int sizeOf(String k,Bitmap b){return b.getAllocationByteCount();}
  };
  Bitmap photo;
  Screen(){super(Main.this);setFocusable(true);setFocusableInTouchMode(true);requestFocus();}
  void box(Canvas c,float x,float y,float w,float h,float r,int color){
   p.setColor(color);c.drawRoundRect(x,y,x+w,y+h,r,r,p);
  }
  void text(Canvas c,String s,float x,float y,float size,int color,boolean strong,float max){
   p.setTypeface(strong?medium:Typeface.DEFAULT);p.setTextSize(size);p.setColor(color);
   float w=p.measureText(s);if(w>max)p.setTextSize(Math.max(16,size*max/w));
   if(p.measureText(s)>max)s=s.substring(0,p.breakText(s,true,max-20,null))+"…";
   p.setTextAlign(Paint.Align.LEFT);c.drawText(s,x,y,p);
  }
  void shade(Canvas c,float x,float y,int[] colors,float[] stops){
   p.setShader(new LinearGradient(0,0,x,y,colors,stops,Shader.TileMode.CLAMP));
   p.setAlpha(255);c.drawRect(0,0,1280,720,p);p.setShader(null);
  }

  final android.util.LruCache<String,Bitmap> smallIcons=new android.util.LruCache<String,Bitmap>(1048576){
   protected int sizeOf(String k,Bitmap b){return b.getAllocationByteCount();}
  };
  Bitmap read(String path,int width){return art.asset(path,width,width,false);}
  Bitmap smallIcon(String id){
   Bitmap b=smallIcons.get(id);
   if(b==null){b=read("marks/"+id+".webp",128);if(b!=null)smallIcons.put(id,b);}
   return b;
  }
  Bitmap card(Item i){
   Bitmap saved=cards.get(i.id);if(saved!=null)return saved;
   Bitmap b=Bitmap.createBitmap(384,216,Bitmap.Config.ARGB_8888);
   Canvas cc=new Canvas(b);cc.drawColor(0xff161623);
   Paint brush=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
   Bitmap logo=read(i.id+".dark.png",1000);
   Bitmap banner=null;
   if(i.id.equals(IDS[1])){banner=read(i.id+".banner.webp",1024);logo=null;}
   else if(i.id.equals(IDS[4]))banner=read(i.id+".banner.png",1024);
   else if(logo==null)banner=read(i.id+".banner.jpg",1024);
   if(i.id.equals(IDS[3])&&smallIcon(i.id)!=null){
    Bitmap mark=smallIcon(i.id);
    int inset=mark.getWidth()/6;
    cc.drawColor(mark.getPixel(mark.getWidth()/2,inset));
    cc.drawBitmap(mark,new Rect(inset,inset,mark.getWidth()-inset,mark.getHeight()-inset),new Rect(84,0,300,216),brush);
   }else if(banner!=null){
    float scale=Math.max(384f/banner.getWidth(),216f/banner.getHeight());
    if(i.id.equals(IDS[2]))scale=Math.min(384f/banner.getWidth(),216f/banner.getHeight());
    float x=scale*banner.getWidth()/2,y=scale*banner.getHeight()/2;
    cc.drawColor(banner.getPixel(1,1));cc.drawBitmap(banner,null,new RectF(192-x,108-y,192+x,108+y),brush);
   }else if(logo!=null){
    float scale=Math.min(280f/logo.getWidth(),119f/logo.getHeight());
    float x=scale*logo.getWidth()/2,y=scale*logo.getHeight()/2;
    cc.drawColor(i.id.equals(NETFLIX)?0xff170d17:i.id.equals(IDS[0])?0xff211520:0xff171926);
    cc.drawBitmap(logo,null,new RectF(192-x,108-y,192+x,108+y),brush);
   }else{
    Bitmap icon=smallIcon(i.id);Drawable fallback=null;
    if(icon!=null||fallback!=null){
     cc.save();Path mask=new Path();mask.addRoundRect(new RectF(138,26,246,134),22,22,Path.Direction.CW);cc.clipPath(mask);
     if(icon!=null)cc.drawBitmap(icon,null,new Rect(138,26,246,134),brush);
     else{fallback.setBounds(138,26,246,134);fallback.draw(cc);}
     cc.restore();
    }
    brush.setTextAlign(Paint.Align.CENTER);brush.setTypeface(medium);brush.setTextSize(31);brush.setColor(0xffdedbee);
    float width=brush.measureText(i.title);if(width>330)brush.setTextSize(31*330/width);
    cc.drawText(i.title,192,icon==null&&fallback==null?120:183,brush);
   }
   cc.drawColor(0x20050814);cards.put(i.id,b);return b;
  }
  final Path brandMark=new Path();
  void nav(Canvas c){
   p.setStyle(Paint.Style.FILL);
   c.save();c.translate(62,43);
   Path mark=brandMark;mark.reset();
   mark.moveTo(9,0);mark.lineTo(36,0);mark.lineTo(30,8);mark.lineTo(3,8);mark.close();
   p.setColor(0xffdcccff);c.drawPath(mark,p);
   mark.reset();mark.moveTo(6,12);mark.lineTo(28,12);mark.lineTo(22,20);mark.lineTo(0,20);mark.close();
   p.setColor(0xffb294ff);c.drawPath(mark,p);
   mark.reset();mark.moveTo(3,24);mark.lineTo(31,24);mark.lineTo(25,32);mark.lineTo(9,32);mark.close();
   p.setColor(0xff815ff1);c.drawPath(mark,p);c.restore();
   text(c,"Emberix",109,69,30,0xffe1def3,true,160);
   text(c,"TV",117+p.measureText("Emberix"),69,30,highlight,true,60);
  }
  int oldTab=-1,oldPos=-1;
  long motion;
  volatile String wanted="";
  Runnable delayed;
  void release(){if(delayed!=null)removeCallbacks(delayed);wanted="";photo=null;cards.evictAll();smallIcons.evictAll();}
  void artFor(Item item){
   String id=(item==null||item.action!=0)?"":item.id;
   if(wanted.equals(id))return;
   wanted=id;photo=null;
   if(delayed!=null)removeCallbacks(delayed);
   if(id.isEmpty())return;
   String icon=item.data==null?"":item.data.optString("iconUrl");
   delayed=()->{
    if(isDestroyed()||art.worker.isShutdown())return;
    art.worker.execute(()->{
     if(!wanted.equals(id))return;
     Bitmap b=art.load(id,icon);
     post(()->{
      if(!wanted.equals(id)||isDestroyed()||b==null)return;
      if(b.getWidth()<=160){smallIcons.put(id,b);cards.remove(id);}
      else photo=b;
      invalidate();
      Log.i("EmberixTV","art "+id+" "+b.getWidth()+"x"+b.getHeight());
     });
    });
   };
   postDelayed(delayed,155);
  }
  void backdrop(Canvas c,Item i){
   artFor(i);
   if(photo!=null){
    int w=photo.getWidth(),h=photo.getHeight();
    float cw=Math.min(w,h*16f/9),ch=cw*9/16;int x=(int)((w-cw)*.54f),y=(int)((h-ch)*.4f);
    if(NETFLIX.equals(wanted)){cw=w*.71f;ch=cw*9/16;x=0;y=(int)(h*.043f);}
    p.setAlpha(255);c.drawBitmap(photo,new Rect(x,y,x+(int)cw,y+(int)ch),new Rect(0,0,1280,720),p);
    c.drawColor(0x48040913);
   }else{
    p.setShader(new RadialGradient(970,300,810,0xff33264d,ink,Shader.TileMode.CLAMP));c.drawRect(0,0,1280,720,p);p.setShader(null);
   }
   shade(c,1280,0,new int[]{0xf0090914,0xcc090914,0x19090914},new float[]{0,.34f,.72f});
   shade(c,0,720,new int[]{0xf0090914,0x4c090914,0x09090914,0xa6090914,ink},new float[]{0,.18f,.48f,.67f,1});
  }
  void menu(Canvas c){
   int x=287;
   int[] widths={142,152,210,234,188};
   for(int j=0;j<5;j++){
    int width=widths[j];
    if(j==tab){
     box(c,x,30,width,60,19,menuFocus?highlight:0xdd28203e);
     if(!menuFocus)box(c,x+width/2-18,84,36,3,2,highlight);
    }
    p.setTypeface(medium);p.setTextSize(25);p.setTextAlign(Paint.Align.CENTER);
    p.setColor(j==tab?(menuFocus?ink:highlight):muted);c.drawText(menu[j],x+width/2f,69,p);
    x+=width+5;
   }
   p.setTextAlign(Paint.Align.LEFT);
  }
  void drawSettings(Canvas c){
   text(c,t(R.string.settings),62,188,53,white,true,660);
   for(int j=0;j<items.size();j++){
    int y=225+j*76;boolean focus=pos==j&&!menuFocus;
    box(c,62,y,537,64,14,focus?highlight:0xff1d1a30);
    text(c,items.get(j).title,87,y+42,25,focus?ink:white,true,490);
   }
   text(c,provider(),662,262,27,highlight,true,530);
   String url=address();
   try{url=Transport.url(url).getHost();}catch(Exception ignored){}
   text(c,url,662,304,23,white,false,530);
   text(c,t(offlineArt?R.string.settings_offline:R.string.settings_online),662,383,22,muted,false,520);
   text(c,"Emberix TV 2.0.1   ·   API "+Build.VERSION.SDK_INT,662,432,22,muted,false,520);
   text(c,t(R.string.copyright),662,490,20,muted,false,520);
  }
  void drawRow(Canvas c,int start,int y){
   for(int k=start;k<Math.min(start+5,items.size());k++){
    Item i=items.get(k);int x=62+(k-start)*234;
    boolean focus=k==pos&&!menuFocus;
    c.save();
    if(focus){
     float z=1+.047f*Math.min(1,(SystemClock.uptimeMillis()-motion)/120f);
     c.scale(z,z,x+107,y+61);
     box(c,x-5,y-5,224,132,15,highlight);
    }
    RectF bounds=new RectF(x,y,x+214,y+122);Path mask=new Path();mask.addRoundRect(bounds,10,10,Path.Direction.CW);c.clipPath(mask);
    p.setAlpha(255);c.drawBitmap(card(i),null,bounds,p);c.drawColor(focus?0x040b0911:0x280b0911);c.restore();
    text(c,i.title,x,y+151,19,focus?highlight:muted,focus,214);
   }
  }
  protected void onDraw(Canvas c){
   if(oldTab!=tab||oldPos!=pos){motion=SystemClock.uptimeMillis();oldTab=tab;oldPos=pos;}
   c.save();c.scale(getWidth()/1280f,getHeight()/720f);c.drawColor(ink);
   Item i=current();backdrop(c,i);nav(c);menu(c);
   if(tab==4)drawSettings(c);
   else{
    String meta=status.isEmpty()?menu[tab]:status;
    text(c,meta,64,151,21,highlight,true,685);
    if(i==null){
     text(c,!query.isEmpty()?t(R.string.empty_find):meta,64,288,37,white,true,1090);
     text(c,tab==2?t(R.string.connect_help):t(R.string.okrefresh),64,362,23,muted,false,1080);
    }else{
     text(c,i.title,60,267,63,white,true,695);
     text(c,i.description(),64,321,23,muted,false,637);
     String action=i.data!=null?t(i.data.optBoolean("pc")?R.string.pc_apps:R.string.download):i.installed()?t(R.string.open):t(R.string.store);
     box(c,63,360,240,56,27,0xff312650);text(c,"›   "+action,86,397,23,white,true,200);
     text(c,(pos+1)+" / "+items.size(),1060,451,19,muted,true,146);
     drawRow(c,pos/5*5,470);
    }
    text(c,t(R.string.menu_tip),64,683,20,muted,false,900);
   }
   c.restore();
   if(SystemClock.uptimeMillis()-motion<130)postInvalidateOnAnimation();
  }
 }
}
