param([Parameter(Mandatory)][string]$Jdk,[Parameter(Mandatory)][string]$Tools,[Parameter(Mandatory)][string]$AndroidJar,[Parameter(Mandatory)][string]$Work)
$ErrorActionPreference="Stop"
New-Item -ItemType Directory -Force -Path $Work | Out-Null
$Work=(Resolve-Path $Work).Path
function Invoke-BuildStep($exe){ & $exe @args; if($LASTEXITCODE){throw "$exe failed"} }
$build=Join-Path $Work ("build-"+[guid]::NewGuid().ToString('N').Substring(0,8))
New-Item "$build\classes","$build\dex" -ItemType Directory | Out-Null
$ks=Join-Path $Work "orbita.p12"
$pass=Join-Path $Work "sign.txt"
if(!(Test-Path $ks)){
 [guid]::NewGuid().ToString("N") | Set-Content $pass -Encoding ascii
 Invoke-BuildStep "$Jdk\bin\keytool.exe" -genkeypair -keystore $ks "-storepass:file" $pass -alias orbita -keyalg RSA -keysize 3072 -validity 10000 -dname CN=Orbita
}
Push-Location $PSScriptRoot
try{
 Invoke-BuildStep "$Tools\aapt.exe" package -f -M AndroidManifest.xml -S res -A assets -I $AndroidJar -J $build -F "$build\app.apk"
 Invoke-BuildStep "$Jdk\bin\javac.exe" -encoding UTF-8 --release 8 -classpath $AndroidJar -d "$build\classes" Main.java Result.java "$build\R.java"
 Invoke-BuildStep "$Jdk\bin\jar.exe" cf "$build\app.jar" -C "$build\classes" .
 Invoke-BuildStep "$Jdk\bin\java.exe" -cp "$Tools\lib\d8.jar" com.android.tools.r8.D8 --min-api 21 --lib $AndroidJar --output "$build\dex" "$build\app.jar"
 Invoke-BuildStep "$Jdk\bin\jar.exe" uf "$build\app.apk" -C "$build\dex" classes.dex
 Invoke-BuildStep "$Tools\zipalign.exe" -f 4 "$build\app.apk" "$build\aligned.apk"
 Invoke-BuildStep "$Jdk\bin\java.exe" -jar "$Tools\lib\apksigner.jar" sign --ks $ks --ks-pass "file:$pass" --v4-signing-enabled false --out "..\Viewport-TV.apk" "$build\aligned.apk"
 Invoke-BuildStep "$Jdk\bin\java.exe" -jar "$Tools\lib\apksigner.jar" verify --verbose --print-certs "..\Viewport-TV.apk"
}finally{Pop-Location}



