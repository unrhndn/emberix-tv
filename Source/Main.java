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
 static final String[] HEAD={"Мировое кино","Кино и сериалы","Онлайн-кинотеатры","Кино и эфир","Телеканалы","Спорт и стримы","Шоу и музыка","Плееры и медиатеки","Видео и трансляции","Инструменты","Видео и эфир","Видео и эфир","Музыка и радио","Музыка и радио","Музыка и радио","Плееры и медиасерверы","Плееры и медиасерверы","Браузеры","Браузеры","Файлы и облако","Файлы и облако","Файлы и облако","Связь","Связь","Связь","Книги и обучение","Книги и обучение","Карты и поездки","Карты и поездки","Фото и творчество","Фото и творчество","Работа и заметки","Работа и заметки","Работа и заметки","Система","Система","Игры","Игры"};
 PackageManager pm;
 Screen screen;
 int tab=0,row=0,col=0,homeCol,request;
 boolean loading,online;
 volatile boolean cancel;
 ProgressDialog progress;
 String token;
 ArrayList<Item> local=new ArrayList<>();
 Item[] base=new Item[IDS.length],home=base;
 Item[][] play=new Item[PLAY.length][];
 ArrayList<Item[]> shopRows=new ArrayList<>();
 ArrayList<String> headings=new ArrayList<>();
 Set<String> playIds=new HashSet<>();
 int first;
 Map<String,Drawable> icons=new HashMap<>();
 class Item {
  String id,title,version="",state="";
  JSONObject data;
  PackageInfo installed;
  boolean update,disabled,conflict;
  Item(String i,String t,JSONObject d){id=i;title=t;data=d;refresh();}
  void refresh(){
   installed=null;disabled=update=conflict=false;
   try{installed=pm.getPackageInfo(id,PackageManager.GET_SIGNATURES);
    disabled=!installed.applicationInfo.enabled;
    if(!icons.containsKey(id)) icons.put(id,pm.getApplicationIcon(installed.applicationInfo));
   }catch(Exception ignored){}
   if(data==null)return;
   version=data.optString("version");
   if(installed!=null){
    try{conflict=!hash(MessageDigest.getInstance("SHA-256").digest(installed.signatures[0].toByteArray())).equals(data.optString("cert"));}
    catch(Exception e){conflict=true;}
    update=data.optInt("code")>installed.versionCode&&!conflict&&!disabled;
   }
   state=installed==null?"Установить":disabled?"Отключено":conflict?"Другая подпись":update?"Обновить":"Установлено";
  }
 }
 @Override protected void onCreate(Bundle b){
  super.onCreate(b);pm=getPackageManager();pair(getIntent());
  for(int i=0;i<base.length;i++)base[i]=new Item(IDS[i],NAMES[i],null);
  for(int r=0;r<PLAY.length;r++){
   play[r]=new Item[PLAY[r].length];
   for(int k=0;k<play[r].length;k++){String[] a=PLAY[r][k].split("[|]");play[r][k]=new Item(a[1],a[0],null);playIds.add(a[1]);}
  }
  rebuild();
  if(b!=null){homeCol=Math.min(home.length-1,Math.max(0,b.getInt("home")));col=homeCol;scroll();}
  screen=new Screen();
  boolean tv=pm.hasSystemFeature("android.software.leanback")||pm.hasSystemFeature("android.hardware.type.television");
  if(tv){setContentView(screen);}
  else{touch=new Directory();setContentView(touch.root);touch.render();if(!token.isEmpty())reload();}
 }
 protected void onSaveInstanceState(Bundle b){b.putInt("home",homeCol);super.onSaveInstanceState(b);}
 void pair(Intent i){
  SharedPreferences s=getPreferences(0);
  token=s.getString("pair","");
  String t=i.getStringExtra("pair");
  if(token.isEmpty()&&t!=null&&t.matches("[0-9a-f]{64}")){
   new AlertDialog.Builder(this).setTitle("Подключить каталог с ПК?").setMessage("Подтвердите только если вы сами запустили Start.cmd на своём компьютере.").setNegativeButton("Отмена",null).setPositiveButton("Подключить",(d,w)->{token=t;s.edit().putString("pair",t).apply();if(tab==1||touch!=null)reload();}).show();
  }
 }
 protected void onNewIntent(Intent i){super.onNewIntent(i);pair(i);if(tab==1||touch!=null)reload();}
 protected void onResume(){
  super.onResume();
  if(resumed){
   screen.cards.clear();icons.clear();
   for(Item i:base)i.refresh();
   for(Item[] group:play)for(Item i:group)i.refresh();
   for(Item i:local)i.refresh();
   rebuild();
  }
  resumed=true;redraw();
 }
 protected void onDestroy(){cancel=true;request++;if(screen!=null){if(screen.delayed!=null)screen.removeCallbacks(screen.delayed);screen.decoder.shutdown();}if(progress!=null)progress.dismiss();super.onDestroy();}
 void say(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
 void launch(Item i){
  if(i.disabled){say("Приложение отключено");return;}
  Intent a=pm.getLeanbackLaunchIntentForPackage(i.id);
  if(a==null)a=pm.getLaunchIntentForPackage(i.id);
  try{if(a!=null){startActivity(a);return;}}catch(Exception ignored){}
  say("Не удалось открыть "+i.title);
 }
 void market(Item i){
  try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("market://details?id="+i.id)).setPackage("com.android.vending"));}
  catch(Exception e){web("https://play.google.com/store/apps/details?id="+Uri.encode(i.id));}
 }
 Directory touch;
 void redraw(){if(touch!=null)touch.render();else if(screen!=null)screen.invalidate();}
 void web(String url){
  Intent open=new Intent(Intent.ACTION_VIEW,Uri.parse(url));
  if(url.contains("youtube.com")){
   Intent browser=new Intent(Intent.ACTION_VIEW,Uri.parse("https://example.org"));
   for(ResolveInfo r:pm.queryIntentActivities(browser,0)){
    if(!r.activityInfo.packageName.contains("youtube")){
     open.setPackage(r.activityInfo.packageName);break;
    }
   }
  }
  try{startActivity(open);}catch(Exception e){say("Нужен браузер для открытия ссылки");}
 }
 void choose(Item i){
  if(i.data!=null){options(i);return;}
  if(!i.id.equals(IDS[0])&&!i.id.equals("com.google.android.youtube")){
   if(i.installed!=null)launch(i);else market(i);
   return;
  }
  ArrayList<String> actions=new ArrayList<>();
  if(i.installed!=null)actions.add("Открыть приложение");
  actions.add("Google Play");actions.add("Открыть сайт YouTube");
  new AlertDialog.Builder(this).setTitle(i.title).setItems(actions.toArray(new String[0]),(dlg,n)->{
   String a=actions.get(n);
   if(a.equals("Google Play"))market(i);
   else if(a.equals("Открыть сайт YouTube"))web("https://m.youtube.com/");
   else launch(i);
  }).show();
 }
 static final int TV_GROUPS=10;
 class Directory extends BaseAdapter {
  final LinearLayout root=new LinearLayout(Main.this);
  final EditText search=new EditText(Main.this);
  final TextView info=new TextView(Main.this);
  final ListView list=new ListView(Main.this);
  final ArrayList<Item> visible=new ArrayList<>();
  final ArrayList<String> labels=new ArrayList<>();
  final ArrayList<TextView> tabs=new ArrayList<>();
  final int lilac=0xffb59cff,muted=0xffa8bad0;
  int mode=0;
  int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}
  GradientDrawable pill(int color){
   GradientDrawable bg=new GradientDrawable();bg.setColor(color);bg.setCornerRadius(dp(14));return bg;
  }
  TextView label(String text,int size,int color){
   TextView t=new TextView(Main.this);t.setText(text);t.setTextSize(size);t.setTextColor(color);t.setGravity(Gravity.CENTER_VERTICAL);return t;
  }
  Directory(){
   root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(0xff0c0d16);root.setPadding(dp(16),dp(8),dp(16),0);
   LinearLayout bar=new LinearLayout(Main.this);
   TextView brand=label("Emberix TV",22,0xffe0dff0);brand.setTypeface(Typeface.DEFAULT_BOLD);
   bar.addView(brand,new LinearLayout.LayoutParams(0,dp(48),1));
   Button refresh=new Button(Main.this);refresh.setText("Обновить ПК");refresh.setAllCaps(false);
   refresh.setOnClickListener(v->{if(token.isEmpty())say("Запустите Start.cmd на сопряжённом ПК");else reload();});
   bar.addView(refresh);root.addView(bar);
   search.setSingleLine(true);search.setHint("Поиск по названию или категории");search.setTextSize(16);
   search.setPadding(dp(14),0,dp(10),0);search.setBackground(pill(0xff27232c));search.setTextColor(0xffe1def1);search.setHintTextColor(muted);
   root.addView(search,-1,dp(48));
   LinearLayout rail=new LinearLayout(Main.this);rail.setPadding(0,dp(7),0,dp(3));
   for(String title:new String[]{"Каталог","Мои","С ПК"}){
    TextView t=label(title,15,lilac);final int id=tabs.size();tabs.add(t);
    t.setGravity(Gravity.CENTER);t.setFocusable(true);
    t.setOnFocusChangeListener((v,f)->{ t.setPaintFlags(f?t.getPaintFlags()|Paint.UNDERLINE_TEXT_FLAG:t.getPaintFlags()&~Paint.UNDERLINE_TEXT_FLAG); });
    t.setOnClickListener(v->{mode=id;render();list.setSelection(0);if(id==2)reload();});
    rail.addView(t,new LinearLayout.LayoutParams(0,dp(48),1));
   }
   root.addView(rail);info.setTextSize(13);info.setTextColor(muted);info.setPadding(dp(4),dp(4),0,dp(8));root.addView(info);
   list.setAdapter(this);list.setDividerHeight(dp(1));list.setSelector(0xff4d426b);
   list.setOnItemClickListener((parent,v,pos,id)->choose(visible.get(pos)));
   root.addView(list,new LinearLayout.LayoutParams(-1,0,1));
   search.addTextChangedListener(new android.text.TextWatcher(){
    public void beforeTextChanged(CharSequence s,int a,int b,int c){}
    public void onTextChanged(CharSequence s,int a,int b,int c){}
    public void afterTextChanged(android.text.Editable s){render();list.setSelection(0);}
   });
  }
  void add(Item i,String group,Set<String> seen,String q){
   if(mode==1&&i.installed==null||mode==2&&i.data==null)return;
   if(!(i.title+" "+group+" "+i.id).toLowerCase(Locale.ROOT).contains(q)||!seen.add(i.id))return;
   visible.add(i);labels.add(group);
  }
  void render(){
   visible.clear();labels.clear();
   String q=search.getText().toString().trim().toLowerCase(Locale.ROOT);Set<String> seen=new HashSet<>();
   for(int n=0;n<tabs.size();n++){
    TextView t=tabs.get(n);t.setBackground(pill(n==mode?lilac:0xff0c0d16));t.setTextColor(n==mode?0xff0c0d16:muted);
   }
   for(Item i:local)add(i,"С компьютера",seen,q);
   for(int r=TV_GROUPS;r<play.length;r++)for(Item i:play[r])add(i,HEAD[r],seen,q);
   for(Item i:base)add(i,"Android TV",seen,q);
   for(int r=0;r<TV_GROUPS;r++)for(Item i:play[r])add(i,HEAD[r],seen,q);
   String status=loading?"Загрузка…":online?"ПК подключён":token.isEmpty()?"ПК не настроен":"ПК недоступен";
   info.setText((visible.isEmpty()?"Ничего не найдено":"Найдено: "+visible.size())+"   ·   "+status);
   notifyDataSetChanged();
  }
  public int getCount(){return visible.size();}
  public Item getItem(int n){return visible.get(n);}
  public long getItemId(int n){return n;}
  public View getView(int n,View reuse,ViewGroup parent){
   LinearLayout row=(LinearLayout)reuse;
   if(row==null){
    row=new LinearLayout(Main.this);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(dp(4),dp(10),dp(4),dp(10));
    ImageView badge=new ImageView(Main.this);badge.setAlpha(.84f);badge.setClipToOutline(true);badge.setBackground(pill(0xff302449));row.addView(badge,dp(44),dp(44));
    LinearLayout lines=new LinearLayout(Main.this);lines.setOrientation(LinearLayout.VERTICAL);lines.setPadding(dp(12),0,0,0);
    lines.addView(label("",17,0xffe1def1));lines.addView(label("",13,muted));row.addView(lines,new LinearLayout.LayoutParams(0,-2,1));
    row.addView(label("›",24,lilac));
   }
   Item i=getItem(n);ImageView image=(ImageView)row.getChildAt(0);Bitmap icon=screen.smallIcon(i.id);if(icon!=null)image.setImageBitmap(icon);else image.setImageDrawable(icons.get(i.id));
   LinearLayout lines=(LinearLayout)row.getChildAt(1);
   ((TextView)lines.getChildAt(0)).setText(i.title);
   String action=i.data!=null?i.state:i.disabled?"Отключено":i.installed!=null?"Открыть":"Google Play";
   ((TextView)lines.getChildAt(1)).setText(labels.get(n)+"  ·  "+action);
   return row;
  }
 }
 boolean resumed;
 void scroll(){first=Math.max(0,Math.min(Math.max(first,homeCol-4),Math.min(homeCol,home.length-5)));}
 void addGroup(List<Item> group,String heading){
  for(int from=0;from<group.size();from+=5){
   shopRows.add(group.subList(from,Math.min(from+5,group.size())).toArray(new Item[0]));
   headings.add(heading);
  }
 }
 void rebuild(){
  String previous=home[homeCol].id;
  Item selected=tab==1&&row>=0?item(row,col):null;
  shopRows.clear();headings.clear();
  ArrayList<Item> installed=new ArrayList<>(Arrays.asList(base));
  Set<String> known=new HashSet<>(Arrays.asList(IDS)),pc=new HashSet<>();
  ArrayList<Item> updates=new ArrayList<>(),available=new ArrayList<>();
  for(Item i:local){
   pc.add(i.id);
   if(i.update)updates.add(i);
   else if(i.installed==null)available.add(i);
  }
  addGroup(updates,"Обновления с ПК");addGroup(available,"С компьютера");
  for(int g=0;g<play.length;g++){
   ArrayList<Item> visible=new ArrayList<>();
   for(Item i:play[g]){
    if(i.installed!=null){
     if(!i.disabled&&known.add(i.id))installed.add(i.id.equals(NETFLIX)?1:installed.size(),i);
    }else if(!pc.contains(i.id))visible.add(i);
   }
   addGroup(visible,"Google Play   ·   "+HEAD[g]);
  }
  for(Item i:local)if(i.installed!=null&&!i.disabled&&known.add(i.id))installed.add(i);
  home=installed.toArray(new Item[0]);
  homeCol=Math.min(homeCol,home.length-1);
  for(int k=0;k<home.length;k++)if(home[k].id.equals(previous))homeCol=k;
  scroll();
  if(shopRows.isEmpty()){shopRows.add(new Item[]{null});headings.add("Каталог");}
  if(tab==0)col=homeCol;
  else if(row<0)col=0;
  else{
   row=Math.min(row,shopRows.size()-1);col=Math.min(col,count(row)-1);
   if(selected!=null)for(int r=0;r<shopRows.size();r++)for(int k=0;k<count(r);k++){
    Item i=item(r,k);if(i!=null&&i.id.equals(selected.id)){row=r;col=k;return;}
   }
  }
 }
 int count(int r){return tab==0?home.length:shopRows.get(r).length;}
 Item item(int r,int c){return tab==0?home[c]:shopRows.get(r)[c];}
 void changed(){
  if(row>=0&&tab==0){homeCol=col;scroll();}
  else if(row<0&&tab==1)col=0;
  Log.i("EmberixTV","tab="+tab+" row="+row+" col="+col+" "+(row<0?"menu":item(row,col)==null?"retry":item(row,col).title));
  redraw();
 }
 void select(int t){tab=t;col=t==0?homeCol:0;if(tab==1||touch!=null)reload();}
 public void onBackPressed(){
  if(touch!=null){
   if(touch.search.length()>0){touch.search.setText("");return;}
   if(pm.hasSystemFeature("android.software.leanback")||pm.hasSystemFeature("android.hardware.type.television")){
    touch=null;setContentView(screen);redraw();return;
   }
   finish();return;
  }
  if(tab==1){select(0);row=0;changed();}
  else if(row<0){row=0;changed();}else finish();
 }
 public boolean onKeyDown(int k,KeyEvent e){
  if(touch!=null)return super.onKeyDown(k,e);
  if(k==KeyEvent.KEYCODE_MENU||k==KeyEvent.KEYCODE_SEARCH){
   touch=new Directory();setContentView(touch.root);touch.render();reload();return true;
  }
  int dx=k==21?-1:k==22?1:0;
  if(dx!=0){
   if(row<0){int t=Math.max(0,Math.min(1,tab+dx));if(t!=tab)select(t);}
   else col=Math.max(0,Math.min(count(row)-1,col+dx));
  }else if(k==19){row=Math.max(-1,row-1);}
  else if(k==20){row=Math.min(tab==0?0:shopRows.size()-1,row+1);}
  else if(k==23||k==66){
   if(e.getRepeatCount()!=0||(progress!=null&&progress.isShowing()))return true;
   if(row<0){row=0;if(tab==1&&!loading)reload();}
   else if(tab==0){if(home[col].id.equals(IDS[0]))choose(home[col]);else if(home[col].installed!=null)launch(home[col]);else market(home[col]);}
   else if(item(row,col)==null)reload();
   else if(item(row,col).data==null){
    Item pick=item(row,col);
    new AlertDialog.Builder(this).setTitle(pick.title).setMessage("Открыть страницу в Google Play? Доступность приложения для этого устройства определяет магазин.")
      .setNegativeButton("Назад",null).setPositiveButton("Google Play",(d,w)->market(pick)).show();
   }
   else options(item(row,col));
  }else return super.onKeyDown(k,e);
  if(row>=0)col=Math.min(col,count(row)-1);changed();return true;
 }
 void options(Item i){
  ArrayList<String> choices=new ArrayList<>();
  if(i.installed!=null&&!i.disabled)choices.add("Открыть");
  if(playIds.contains(i.id)||Arrays.asList(IDS).contains(i.id))choices.add("Google Play");
  if(i.installed==null||i.update)choices.add(i.state);
  choices.add("Проверить загрузку");choices.add("Обновить каталог");
  String info=i.title+"   ·   "+i.version+"   ·   "+(i.data.optLong("total")+1048575)/1048576+" МБ";
  new AlertDialog.Builder(this).setTitle(info).setItems(choices.toArray(new String[0]),(dlg,n)->{
   String s=choices.get(n);
   if(s.equals("Открыть"))launch(i);
   else if(s.equals("Google Play"))market(i);
   else if(s.equals("Обновить каталог"))reload();
   else if(s.equals("Проверить загрузку"))transfer(i,false);
   else new AlertDialog.Builder(this).setTitle(s+" "+i.title+"?").setMessage("Источник — ваш ПК\n"+i.id+"\n"+(i.installed==null?"":i.installed.versionName+" → ")+i.version+"\nУстановку нужно подтвердить в Android. Если система запрещает неизвестные источники, установка будет недоступна.")
    .setNegativeButton("Отмена",null).setPositiveButton("Загрузить",(d,w)->transfer(i,true)).show();
  }).show();
 }
 static String hash(byte[] bytes){StringBuilder s=new StringBuilder();for(byte b:bytes)s.append(String.format(Locale.US,"%02x",b&255));return s.toString();}
 String mac(String msg)throws Exception{
  javax.crypto.Mac m=javax.crypto.Mac.getInstance("HmacSHA256");
  m.init(new javax.crypto.spec.SecretKeySpec(token.getBytes("UTF-8"),"HmacSHA256"));
  return hash(m.doFinal(msg.getBytes("UTF-8")));
 }
 HttpURLConnection get(String path,String nonce)throws Exception{
  HttpURLConnection c=(HttpURLConnection)new URL("http://127.0.0.1:38741/"+path).openConnection();
  c.setConnectTimeout(3000);c.setReadTimeout(15000);c.setInstanceFollowRedirects(false);
  
  c.setRequestProperty("X-Nonce",nonce);
  c.setRequestProperty("Authorization","Bearer "+mac(nonce+"/"+path));
  if(c.getResponseCode()!=200){c.disconnect();throw new IOException("Нет связи с каталогом");}return c;
 }
 void reload(){
  int seq=++request;if(token.isEmpty()){loading=false;online=false;redraw();return;}loading=true;redraw();
  new Thread(()->{
   JSONArray arr=null;
   try{
    String nonce=UUID.randomUUID().toString().replace("-","");HttpURLConnection c=get("catalog",nonce);
    try(InputStream in=c.getInputStream();ByteArrayOutputStream out=new ByteArrayOutputStream()){
     byte[] b=new byte[8192];int n;while((n=in.read(b))!=-1){out.write(b,0,n);if(out.size()>2097152)throw new IOException();}
     String body=out.toString("UTF-8");
     if(!mac(nonce+body).equals(c.getHeaderField("X-Signature")))throw new IOException("MAC");
     arr=new JSONArray(body);
    }finally{c.disconnect();}
   }catch(Exception e){Log.w("EmberixTV","catalog "+e);}
   final JSONArray data=arr;
   runOnUiThread(()->{
    if(seq!=request)return;
    loading=false;online=data!=null;local.clear();
    if(online)for(int n=0;n<data.length();n++){JSONObject d=data.optJSONObject(n);if(d!=null)local.add(new Item(d.optString("id"),d.optString("title"),d));}
    rebuild();changed();
    Log.i("EmberixTV","catalog count="+local.size());
   });
  }).start();
 }
 void transfer(Item i,boolean install){
  long total=i.data.optLong("total");
  if(progress!=null&&progress.isShowing())return;
  if(install&&new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes()<total*2+100*1048576L){
   say("Мало места на устройстве");return;
  }
  cancel=false;progress=new ProgressDialog(this);
  progress.setTitle((install?"Загрузка · ":"Проверка · ")+i.title);
  progress.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);progress.setMax(100);
  progress.setCanceledOnTouchOutside(false);progress.setOnCancelListener(d->cancel=true);progress.show();
  new Thread(()->{
   PackageInstaller installer=pm.getPackageInstaller();
   PackageInstaller.Session session=null;int sid=-1;boolean committed=false;
   try{
    if(install){
     PackageInstaller.SessionParams params=new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
     params.setAppPackageName(i.id);params.setSize(total);
     sid=installer.createSession(params);session=installer.openSession(sid);
    }
    long received=0;int last=-1;byte[] buf=new byte[65536];JSONArray parts=i.data.getJSONArray("parts");
    for(int k=0;k<parts.length();k++){
     JSONObject part=parts.getJSONObject(k);String sha=part.getString("sha");long size=part.getLong("size");
     MessageDigest md=MessageDigest.getInstance("SHA-256");
     HttpURLConnection c=get(sha,UUID.randomUUID().toString().replace("-",""));
     try(InputStream in=c.getInputStream();OutputStream out=install?session.openWrite(k==0?"base.apk":"split"+k+".apk",0,size):null){
      int n;long partSize=0;
      while((n=in.read(buf))!=-1){
       if(cancel)throw new InterruptedIOException();
       if((partSize+=n)>size)throw new IOException();
       md.update(buf,0,n);if(out!=null)out.write(buf,0,n);
       received+=n;final int pct=(int)(100*received/total);
       if(pct!=last){last=pct;runOnUiThread(()->progress.setProgress(pct));}
      }
      if(partSize!=size||!hash(md.digest()).equals(sha))throw new IOException("SHA-256");
      if(install)session.fsync(out);
     }finally{c.disconnect();}
    }
    if(cancel||received!=total)throw new IOException();
    Log.i("EmberixTV","verified "+i.id+" bytes="+received+" parts="+parts.length()+" install="+install);
    if(install){
     PendingIntent pi=PendingIntent.getActivity(this,sid,new Intent(this,Result.class),PendingIntent.FLAG_UPDATE_CURRENT);
     session.commit(pi.getIntentSender());committed=true;
    }else runOnUiThread(()->say("Загрузка проверена · "+i.title+" · SHA-256 совпадает"));
   }catch(Exception e){Log.w("EmberixTV","transfer",e);if(!cancel)runOnUiThread(()->say("Ошибка загрузки или установки. Проверьте ПК и свободное место."));}
   finally{
    if(session!=null)session.close();
    if(!committed&&sid>=0)try{installer.abandonSession(sid);}catch(Exception ignored){}
    runOnUiThread(()->{if(!isDestroyed())progress.dismiss();});
   }
  }).start();
 }
 class Screen extends View{
  final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG|Paint.DITHER_FLAG);
  final Typeface medium=Typeface.create("sans-serif-medium",0);
  final int white=0xffe0def0,muted=0xffc0c8d5,ink=0xff090a12,highlight=0xffb69bff;
  final String[] copy={
   "Видео, прямые эфиры и любимые каналы",
   "Шоу, сериалы и телеканалы в эфире",
   "Клипы, трансляции и видео от авторов",
   "Управление подключением и профилями",
   "Фильмы и сериалы на большом экране"};
  String subtitle(Item i){
   for(int k=0;k<IDS.length;k++)if(i.id.equals(IDS[k]))return copy[k];
   switch(i.id){
    case NETFLIX:return "Фильмы, сериалы и шоу Netflix";
    case "ru.kinopoisk.tv":return "Кино, сериалы и спортивные трансляции";
    case "gpm.tnt_premier":return "Оригинальные сериалы, фильмы и шоу";
    case "org.videolan.vlc":return "Видео и музыка с дисков и из сети";
    case "org.jellyfin.androidtv":return "Фильмы и сериалы с вашего сервера";
    case "org.xbmc.kodi":return "Домашняя коллекция фильмов и музыки";
   }
   for(int r=0;r<play.length;r++)for(Item x:play[r])if(x.id.equals(i.id))return HEAD[r];
   return "Приложение на телевизоре";
  }
  final Map<String,Bitmap> cards=new LinkedHashMap<String,Bitmap>(24,.75f,true){
   protected boolean removeEldestEntry(Map.Entry<String,Bitmap> e){return size()>21;}
  };

  Bitmap photo;
  long motion;
  int oldTab=-2,oldRow=-2,oldCol=-2;
  Screen(){super(Main.this);setFocusable(true);requestFocus();}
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
  final android.util.LruCache<String,Bitmap> smallIcons=new android.util.LruCache<>(28);
  Bitmap read(String name,int maxWidth){
   try{
    BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;o.inScaled=false;
    try(InputStream stream=getAssets().open(name)){BitmapFactory.decodeStream(stream,null,o);}
    o.inJustDecodeBounds=false;o.inSampleSize=1;
    while(o.outWidth/o.inSampleSize>maxWidth)o.inSampleSize*=2;
    try(InputStream stream=getAssets().open(name)){return BitmapFactory.decodeStream(stream,null,o);}
   }catch(IOException ex){return null;}
  }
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
    Bitmap icon=smallIcon(i.id);Drawable fallback=icons.get(i.id);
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
   for(int j=0;j<2;j++){
    int x=795+j*155;
    if(tab==j&&row<0)box(c,x-18,35,137,51,27,0xff362958);
    text(c,j==0?"Главная":"Магазин",x,69,25,tab!=j?muted:row<0?0xffd1bfff:white,tab==j,122);
    if(tab==j&&row>=0)box(c,x+1,82,98,3,2,highlight);
   }
   text(c,android.text.format.DateFormat.format("HH:mm",System.currentTimeMillis()).toString(),1145,69,28,white,false,80);
  }
  volatile String wanted="";
  long fade;
  Bitmap previous;
  boolean frameNetflix,previousNetflix;
  Runnable delayed;
  final java.util.concurrent.ExecutorService decoder=java.util.concurrent.Executors.newSingleThreadExecutor();
  void updateArt(Item i){
   final String id=i==null?"none":i.id;
   if(id.equals(wanted))return;
   wanted=id;
   if(delayed!=null)removeCallbacks(delayed);
   delayed=()->decoder.execute(()->{
    if(!id.equals(wanted))return;
    Bitmap decoded=read("scene/"+id+".jpg",2600);
    if(decoded==null)decoded=read("scene/"+id+".webp",2600);
    final Bitmap result=decoded;
    post(()->{
     if(!id.equals(wanted)||isDestroyed())return;
     previousNetflix=frameNetflix;frameNetflix=NETFLIX.equals(id);
     previous=photo;photo=result;fade=SystemClock.uptimeMillis();
     Log.i("EmberixTV","art "+id+" "+(photo==null?"fallback":"ready"));
     invalidate();
    });
   });
   postDelayed(delayed,120);
  }
  void layer(Canvas c,Bitmap b,int alpha){
   if(b==null)return;
   float w=b.getWidth(),h=b.getHeight(),aspect=16f/9;
   float crop=Math.min(w,h*aspect),cropH=crop/aspect;
   int x=Math.round((w-crop)*.54f),y=Math.round((h-cropH)*.40f);
   if(b==photo?frameNetflix:previousNetflix){
    crop=w*.71f;cropH=crop/aspect;x=0;y=(int)(h*.043f);
   }
   p.setAlpha(alpha);c.drawBitmap(b,new Rect(x,y,Math.min((int)w,x+Math.round(crop)),Math.min((int)h,y+Math.round(cropH))),new RectF(0,0,1280,720),p);p.setAlpha(255);
  }
  void backdrop(Canvas c){
   updateArt(tab==0?home[homeCol]:item(Math.max(0,row),col));
   float t=Math.min(1f,(SystemClock.uptimeMillis()-fade)/300f);
   if(t<1){
    layer(c,previous,photo==null?(int)(255*(1-t)):255);
    postInvalidateOnAnimation();
   }else previous=null;
   layer(c,photo,(int)(255*t));
   c.drawColor(0x47040815);
   shade(c,1280,0,new int[]{0xf0060810,0xde060810,0xb8060810,0x69060810,0x18060810},new float[]{0,.18f,.36f,.49f,.65f});
   // Shade the navigation and the rail independently of the illuminated part of the poster.
   if(tab==0)shade(c,0,720,new int[]{0xe107090f,0xab07090f,0x0b07090f,0x0507090f,0x9d07090f,ink,ink},new float[]{0,.10f,.245f,.47f,.66f,.86f,1});
   else shade(c,0,720,new int[]{0xe107090f,0xab07090f,0x0b07090f,0x0907090f,0x8f07090f,0xf507090f},new float[]{0,.10f,.245f,.46f,.67f,.90f});
  }
  void feature(Canvas c){
   Item app=home[homeCol];
   backdrop(c);
   text(c,app.title,60,259,67,white,true,580);
   text(c,subtitle(app),63,311,25,0xffb8bacb,false,562);
   box(c,63,353,app.installed==null?209:173,54,27,0xff2b2441);
   p.setColor(highlight);Path play=new Path();play.moveTo(90,370);play.lineTo(90,390);play.lineTo(106,380);play.close();c.drawPath(play,p);
   text(c,app.installed==null?"Google Play":"Открыть",116,388,23,white,true,app.installed==null?145:114);
   for(int k=first;k<first+5;k++)if(k!=col||row<0)tile(c,0,k,497);
   if(row==0)tile(c,0,col,497);
   if(first>0)chevron(c,29,-1);
   if(first+5<home.length)chevron(c,1251,1);
   if(home.length>5){
    float unit=170f/home.length;
    box(c,555,659,170,4,2,0xff413857);
    box(c,555+unit*first,659,unit*5,4,2,highlight);
   }
  }
  void chevron(Canvas c,int x,int dir){
   p.setStyle(Paint.Style.STROKE);p.setColor(muted);p.setStrokeWidth(3.5f);
   Path path=new Path();path.moveTo(x-5*dir,548);path.lineTo(x+5*dir,558);path.lineTo(x-5*dir,568);
   c.drawPath(path,p);p.setStyle(Paint.Style.FILL);
  }
  void tile(Canvas c,int r,int k,int y){
   Item i=item(r,k);
   int x=62+235*(tab==0?k-first:k),w=216,h=122;
   boolean focus=row==r&&col==k;
   c.save();
   if(focus){
    float t=Math.min(1f,(SystemClock.uptimeMillis()-motion)/125f);
    float z=1+.056f*t*(2-t);c.scale(z,z,x+w/2f,y+h/2f);
    if(t<1)postInvalidateOnAnimation();
    for(int b=12;b>=6;b-=2)box(c,x-b,y-b,w+b*2,h+b*2,8+b,0x129270ff);
    box(c,x-5,y-5,w+10,h+10,13,highlight);box(c,x-2,y-2,w+4,h+4,10,ink);
   }
   RectF rect=new RectF(x,y,x+w,y+h);
   Path mask=new Path();mask.addRoundRect(rect,8,8,Path.Direction.CW);c.clipPath(mask);
   if(i==null){
    box(c,x,y,w,h,8,0xff252831);
    text(c,loading?"Загрузка…":online?"Обновить":"Подключить ПК",x+21,y+69,22,white,true,176);
   }else{
    Bitmap b=card(i);p.setAlpha(255);c.drawBitmap(b,null,rect,p);c.drawColor(focus?0x0a050910:0x38050910);
    if(i.update){p.setColor(0xffc7adff);c.drawCircle(x+w-15,y+15,7,p);}
   }
   c.restore();
  }
  void shop(Canvas c){
   int active=Math.max(0,row),total=shopRows.size();
   int start=active;
   backdrop(c);
   Item i=item(active,col);
   String status=loading?"Подключение к ПК…":online?"ПК подключён":token.isEmpty()?"Встроенный каталог":"ПК недоступен   ·   Запустите Start.cmd";
   p.setColor(loading?muted:(online||token.isEmpty())?highlight:0xffb5aabe);c.drawCircle(81,135,4,p);
   text(c,status,95,142,19,muted,false,505);text(c,"Меню  ·  Поиск",94,175,18,highlight,true,300);
   String title=i==null?(loading?"Подключение…":online?"Всё установлено":"Нет связи с ПК"):i.title;
   String detail=i==null?(loading?"":online?"Новых приложений и обновлений нет":"ОК для повторного подключения"):headings.get(active);
   if(i!=null&&i.data!=null)detail="С компьютера   ·   "+i.state+"   ·   "+(i.installed==null?i.version:i.installed.versionName)+(i.update?" → "+i.version:"");
   text(c,title,76,308,76,0xffd6d4e4,false,601);
   text(c,detail,79,371,23,0xffbdc4cf,false,560);
   for(int r=start;r<Math.min(start+2,total);r++){
    int y=442+(r-start)*212;
    String s=headings.get(r);
    if(r!=active)text(c,s,62,y-24,23,0xffc1c7d2,true,550);
    for(int k=0;k<count(r);k++)if(r!=row||k!=col)tile(c,r,k,y);
    if(row==r)tile(c,r,col,y);
    if(r!=active)shade(c,0,720,new int[]{0,0,0x4d07090f},new float[]{0,.91f,1});
   }
  }
  protected void onDraw(Canvas c){
   if(oldRow!=row||oldCol!=col||oldTab!=tab){
    motion=SystemClock.uptimeMillis();oldRow=row;oldCol=col;oldTab=tab;
   }
   c.save();c.scale(getWidth()/1280f,getHeight()/720f);c.drawColor(ink);
   if(tab==0)feature(c);else shop(c);
   nav(c);c.restore();postInvalidateDelayed(30000);
  }
 }
}


