package local.orbita.community;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.os.Bundle;
import android.widget.Toast;
public class Result extends Activity {
 protected void onCreate(Bundle b){
  super.onCreate(b);
  int s=getIntent().getIntExtra(PackageInstaller.EXTRA_STATUS,1);
  if(s==PackageInstaller.STATUS_PENDING_USER_ACTION){
   try{startActivity((Intent)getIntent().getParcelableExtra(Intent.EXTRA_INTENT));}
   catch(Exception e){message("Установщик Android недоступен");}
  }else message(s==0?"Приложение установлено":s==PackageInstaller.STATUS_FAILURE_BLOCKED?"Установка запрещена настройками Android":s==PackageInstaller.STATUS_FAILURE_ABORTED?"Установка отменена":"Android не установил пакет · код "+s);
  finish();
 }
 void message(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
}
