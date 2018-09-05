package tech.iotait.asiacup.activities;

import android.support.v7.app.AppCompatActivity;
import android.widget.Toast;

public abstract class BaseActivity extends AppCompatActivity {

    public String TAG(){
        return this.getClass().getSimpleName();
    }

    public void showToast(String str){
        Toast.makeText(this, str, Toast.LENGTH_SHORT).show();
    }

    public void showSnackBar(){
    }
}
