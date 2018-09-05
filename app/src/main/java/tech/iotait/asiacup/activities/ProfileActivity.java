package tech.iotait.asiacup.activities;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;

import tech.iotait.asiacup.R;

public class ProfileActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        showToast(TAG());
    }
}
