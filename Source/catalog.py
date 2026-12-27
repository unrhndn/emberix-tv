"""Личная библиотека для Android. Python 3.11+ / Windows."""
import zipfile, base64, hmac, hashlib, http.server, json, os, re, secrets, shutil, subprocess, threading, time
from pathlib import Path

root = Path(__file__).resolve().parents[1]
apps = root/'Apps'
config = json.loads((root/'pc.json').read_text('utf8'))
bt, java, adb = map(Path, (config['bt'], config['java'], config['adb']))
tv = config['tv']
mp = Path(os.environ['ProgramFiles'])/'Windows Defender/MpCmdRun.exe'
keyfile = root/'.pair'
if not keyfile.exists():
    keyfile.write_text(secrets.token_hex(32))
key = keyfile.read_text().strip()
assert re.fullmatch('[0-9a-f]{64}',key)
names = {'com.google.android.youtube.tv':'YouTube','rtb.mobile.android':'RUTUBE','com.vk.tv':'VK Видео','com.happproxy':'Happ','mobi.zona.tvlite':'Zona TV'}
def run(*args,timeout=90):
    return subprocess.check_output(args,stderr=subprocess.STDOUT,timeout=timeout).decode('utf8','replace').strip()
def digest(p):
    with p.open('rb') as f:
        return hashlib.file_digest(f,'sha256').hexdigest()
def scan(p):
    out = run(mp,'-Scan','-ScanType','3','-File',p,'-DisableRemediation',timeout=600)
    print(p.name, '— Defender OK')
def compatible(minimum, native, sdk, abis):
    return minimum <= sdk and (not native or bool(set(native).intersection(abis)))
def profile():
    if ':' in tv: run(adb,'connect',tv,timeout=12)
    def prop(name): return device('shell','getprop',name)
    if prop('ro.product.model')!=config['model']: raise ValueError('Модель не совпадает с pc.json')
    sdk=int(prop('ro.build.version.sdk'))
    abis=tuple(filter(None,(prop('ro.product.cpu.abilist') or prop('ro.product.cpu.abi')).split(',')))
    if sdk<21 or not abis: raise ValueError('Нужен Android 5.0+ и список ABI')
    return sdk,abis
def connect():
    global sdk,abis,cachefile,cache
    sdk,abis=profile()
    print('Android API',sdk,' / ',','.join(abis))
    tag=hashlib.sha256(repr((sdk,abis)).encode()).hexdigest()[:16]
    cachefile=root/('.checks-'+tag)
    cache=json.loads(cachefile.read_text('utf8')) if cachefile.exists() else {}

def inspect(p):
    if p.is_symlink() or not p.resolve().is_relative_to(apps.resolve()):
        raise ValueError('ссылка вне Apps')
    h = digest(p)
    if h not in cache:
        scan(p)
        sig = run(java,'-jar',bt/'lib/apksigner.jar','verify','--min-sdk-version',str(sdk),'--max-sdk-version',str(sdk),'--print-certs',p)
        cert = re.search(r'certificate SHA-256 digest: ([a-f0-9]+)',sig)[1]
        a = subprocess.run([bt/'aapt.exe','dump','badging',p], capture_output=True,timeout=30)
        # Zona's banner resource resides in the TV density split.
        if a.returncode and not (b"name='mobi.zona.tvlite'" in a.stdout and b"android:banner" in a.stderr):
            raise ValueError('нечитаемый манифест APK')
        info = a.stdout.decode('utf8','replace')
        d = dict(re.findall(r"(\w+)='([^']*)'",info.splitlines()[0]))
        minimum = re.search(r"^sdkVersion:'([^']+)",info,re.M)
        abi = re.search(r"^native-code:(.*)",info,re.M)
        label = re.search(r"^application-label(?:-ru)?:'([^']+)",info,re.M)
        if a.returncode and not minimum: raise ValueError('не удалось проверить совместимость APK')
        if not d.get('name') or not d.get('versionCode'): raise ValueError('не удалось прочитать пакет')
        native=re.findall(r"'([^']+)'",abi[1]) if abi else []
        with zipfile.ZipFile(p) as archive:
            native.extend(x.split('/')[1] for x in archive.namelist() if x.startswith('lib/') and x.endswith('.so') and x.count('/')==2)
        if not compatible(int(minimum[1]) if minimum else 1,native,sdk,abis):
            raise ValueError('не подходит для API %s / %s'%(sdk,','.join(abis)))
        if digest(p)!=h: raise ValueError('файл изменился')
        cache[h] = dict(id=d['name'],version=d['versionName'],code=int(d['versionCode']),split=d.get('split',''),cert=cert,
                        title=names.get(d['name'],label[1] if label else d['name']),size=p.stat().st_size,sha=h)
        if d['name'] not in names and not d.get('split'):
            icons = re.findall(r"^application-icon-\d+:'([^']+\.(?:png|webp|jpg))'",info,re.M)
            banners = re.findall(r" banner='([^']+\.(?:png|webp|jpg))'",info)
            with zipfile.ZipFile(p) as archive:
                for name in banners + icons[::-1]:
                    if name in archive.namelist() and archive.getinfo(name).file_size <= 48000:
                        cache[h]['icon'] = base64.b64encode(archive.read(name)).decode('ascii')
                        break
        cachefile.write_text(json.dumps(cache),'utf8')
    return cache[h]
def index():
    apps.mkdir(exist_ok=True)
    found, files = {}, {}
    for p in sorted(apps.iterdir()):
        paths = sorted(p.glob('*.apk')) if p.is_dir() else [p] if p.suffix.lower()=='.apk' else []
        if not paths: continue
        try:
            items = [inspect(f) for f in paths]
            bases = [i for i in items if not i['split']]
            if len(bases)!=1 or len({(i['id'],i['code'],i['cert']) for i in items})!=1 or len({i['split'] for i in items})!=len(items):
                raise ValueError('нужна одна база и её части одной версии и подписи')
            b = bases[0]
            if b['id'] in found and found[b['id']]['code']>=b['code']: continue
            found[b['id']] = dict(b,parts=[dict(size=i['size'],sha=i['sha']) for i in sorted(items,key=lambda i:i['split'])],total=sum(i['size'] for i in items))
            files.update({i['sha']:f for i,f in zip(items,paths)})
            print(b['title'],b['version'],len(items),'APK',b['cert'][:12])
        except Exception as e:
            print('Пропуск',p.name,e, getattr(e,'output',b'')[:200])
    return sorted(found.values(),key=lambda i:list(names).index(i['id']) if i['id'] in names else 100),files
def mac(message):
    return hmac.new(key.encode(),message,hashlib.sha256).hexdigest()
class Handler(http.server.BaseHTTPRequestHandler):
    def do_GET(self):
        nonce=self.headers.get('X-Nonce','')
        if not re.fullmatch('[0-9a-f]{32}',nonce) or not secrets.compare_digest(self.headers.get('Authorization',''),'Bearer '+mac((nonce+self.path).encode())):
            return self.send_error(403)
        entries, files = library
        if self.path=='/catalog':
            data = json.dumps(entries).encode()
            self.send_response(200)
            self.send_header('X-Signature',mac(nonce.encode()+data))
            self.send_header('Content-Length',str(len(data)))
            self.end_headers()
            self.wfile.write(data)
            return
        h = self.path[1:]
        p = files.get(h)
        if not p or not p.resolve().is_relative_to(apps.resolve()) or digest(p)!=h:
            return self.send_error(404)
        with p.open('rb') as f:
            self.send_response(200)
            self.send_header('Content-Length',str(p.stat().st_size))
            self.end_headers()
            shutil.copyfileobj(f,self.wfile,131072)
def device(*args):
    return run(adb,'-s',tv,*args,timeout=12)
def link():
    while True:
        try:
            if profile()!=(sdk,abis): raise ValueError('Профиль Android изменился, перезапустите каталог')
            if 'tcp:38741 tcp:38741' not in device('reverse','--list'):
                device('reverse','tcp:38741','tcp:38741')
            if not (root/'.paired').exists() or (root/'.paired').read_text().strip()!=hashlib.sha256(key.encode()).hexdigest():
                result=device('shell','am','start','-n','local.orbita.community/.Main','--es','pair',key)
                if 'Error' in result or 'Exception' in result: raise ValueError()
                (root/'.paired').write_text(hashlib.sha256(key.encode()).hexdigest())
            if not getattr(link,'ok',False): print('Android подключён')
            link.ok=True
        except Exception:
            if getattr(link,'ok',None)!=False: print('Ожидание Android',tv)
            link.ok=False
        time.sleep(15)
if __name__=='__main__':
    scan(adb)
    if not config.get('model') or not tv: raise SystemExit('Укажите tv и model в pc.json')
    if not all(f.is_file() for f in (java,bt/'aapt.exe',bt/'lib/apksigner.jar')):
        raise SystemExit('Укажите в pc.json папки инструментов этого ПК')
    try: connect()
    except (subprocess.CalledProcessError,subprocess.TimeoutExpired):
        raise SystemExit('Нет соединения ADB. Проверьте tv в pc.json, сеть и разрешение отладки на телевизоре.')
    except (ValueError,OSError) as e:
        raise SystemExit('Проверьте подключение Android и модель в pc.json. '+str(e))
    library=index()
    print('Записей в библиотеке:',len(library[0]))
    if '--check' not in __import__('sys').argv:
        server=http.server.ThreadingHTTPServer(('127.0.0.1',38741),Handler)
        threading.Thread(target=link,daemon=True).start()
        print('Каталог запущен. Для остановки закройте окно.')
        try: server.serve_forever()
        except KeyboardInterrupt: pass

