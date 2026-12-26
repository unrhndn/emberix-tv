@echo off
cd /d "%~dp0"
chcp 65001 >nul
if not exist pc.json (
 echo Copy pc.example.json to pc.json and configure your own Android device. See README.md.
 pause
 exit /b 1
)
python -B -X utf8 -u Source\catalog.py
pause
