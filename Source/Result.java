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
   catch(Exception e){message(getString(R.string.session));}
  }else message(s==0?getString(R.string.success):s==PackageInstaller.STATUS_FAILURE_BLOCKED?getString(R.string.blocked):s==PackageInstaller.STATUS_FAILURE_ABORTED?getString(R.string.cancelled):getString(R.string.failed)+" · "+s);
  finish();
 }
 void message(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
}
