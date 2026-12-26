@echo off
goto :run
'''
:run
chcp 65001 >nul
python -B -X utf8 -x "%~f0" %*
if not "%~1"=="--test" pause
exit /b
'''
from pathlib import Path
import hashlib,hmac,json,subprocess,sys,http.client,secrets
def check():
    root=Path(__file__).resolve().parent
    port=38741
    print('Viewport TV')
    if not (root/'pc.json').exists() or not (root/'.pair').exists():
        print('Не найдена настройка каталога. Проверьте папку магазина и Start.cmd.');return
    cfg=json.loads((root/'pc.json').read_text('utf8'))
    key=(root/'.pair').read_text().strip().encode()
    def mac(data):return hmac.new(key,data,hashlib.sha256).hexdigest()
    def get(path):
        n=secrets.token_hex(16)
        c=http.client.HTTPConnection('127.0.0.1',port,timeout=20)
        try:
            c.request('GET',path,headers={'X-Nonce':n,'Authorization':'Bearer '+mac((n+path).encode())})
            r=c.getresponse()
            if r.status!=200:raise ValueError('Сервер отклонил запрос')
            if path=='/catalog':
                data=r.read(2097153)
                if not hmac.compare_digest(r.getheader('X-Signature',''),mac(n.encode()+data)):raise ValueError('Ошибка подписи каталога')
                return json.loads(data)
            digest=hashlib.sha256()
            size=0
            while b:=r.read(131072):
                size+=len(b);digest.update(b)
            if digest.hexdigest()!=path[1:]:raise ValueError('Ошибка проверки файла')
            return size
        finally:c.close()
    try:
        entries=get('/catalog')
        print('Сервер работает. Приложений в библиотеке:',len(entries))
        if entries:
            item=next((i for i in entries if i['id']=='org.videolan.vlc'),min(entries,key=lambda i:i['total']))
            size=sum(get('/'+p['sha']) for p in item['parts'])
            if size!=item['total']:raise ValueError('Неполный файл')
            print('Передача на самом ПК проверена.',item['title'],size,'байт. SHA-256 совпадает.')
    except OSError: print('Нет ответа от сервера. Откройте Start.cmd и дождитесь проверки файлов.')
    except ValueError as exc: print('Ошибка каталога:',exc)
    try:
        rev=subprocess.check_output([cfg['adb'],'-s',cfg['tv'],'reverse','--list'],timeout=10,stderr=subprocess.DEVNULL).decode()
        print('Канал к устройству настроен.' if ('tcp:%s tcp:%s'%(port,port)) in rev else 'Канал к устройству не найден.')
    except (OSError,subprocess.SubprocessError):print('Подключение к Android не подтверждено.')
    print('Для проверки на самом устройстве откройте Магазин, выберите приложение с ПК и нажмите «Проверить загрузку».')
check()
