package tech.iotait.asiacup.activities;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.v4.app.FragmentManager;
import android.support.v7.widget.Toolbar;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.gcm.GcmNetworkManager;
import com.google.android.gms.gcm.OneoffTask;
import com.google.android.gms.gcm.PeriodicTask;
import com.google.android.gms.gcm.Task;
import com.mikepenz.materialdrawer.Drawer;

import dmax.dialog.SpotsDialog;
import tech.iotait.asiacup.BaseApp;
import tech.iotait.asiacup.DataRequests.HttpsHelper;
import tech.iotait.asiacup.DataRequests.ResponseCallback;
import tech.iotait.asiacup.R;
import tech.iotait.asiacup.dialogs.NoInternateAlert;
import tech.iotait.asiacup.interfaces.ClickFromDialog;
import tech.iotait.asiacup.interfaces.ConnectionListener;
import tech.iotait.asiacup.models.count_down.CountDown;
import tech.iotait.asiacup.preferences.AppPreferences;
import tech.iotait.asiacup.services.ConnectionService;
import tech.iotait.asiacup.services.ServiceScheduler;
import tech.iotait.asiacup.utilities.ConnectionDetector;
import tech.iotait.asiacup.utilities.Constants;
import tech.iotait.asiacup.utilities.DrawerUtil;

import static tech.iotait.asiacup.utilities.Constants.PERIODIC_SYNC_TAG;

public class HomeActivity extends BaseActivity implements View.OnClickListener, ResponseCallback<CountDown>, ConnectionListener, ClickFromDialog {
    private Context context;
//    private AdView mAdMobAdView;

    private ConnectionDetector con;

    private HttpsHelper httpsHelper;
    protected AlertDialog loadingDialog;

    private Toolbar toolbar;
    private Drawer drawer;

    private LinearLayout button1;
    private LinearLayout button2;
    private LinearLayout button3;
    private LinearLayout button4;
    private LinearLayout button5;
    private LinearLayout button6;

    //----- inits
    private TextView Title_text;
    private TextView timer_title;
    private TextView Date;
    //---- first country
    private ImageView first_country_flag;
    private TextView first_country_name;
    //---- second country
    private ImageView second_country_flag;
    private TextView second_country_name;
    //----- count down
    private TextView count_down_time;
    private TextView minutes;
    private TextView seconds;

    private ServiceScheduler serviceScheduler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        this.context = this;

        //navigation
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
//        getSupportActionBar().setTitle(R.string.title_history);
        drawer = new DrawerUtil().getDrawer(this, toolbar);

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);

        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
        button6.setOnClickListener(this);


        httpsHelper = new HttpsHelper(context);
        loadingDialog = new SpotsDialog.Builder().setContext(this).setTheme(R.style.Custom).build();


        loadingDialog.show();
        httpsHelper.getUpComingMatches(this);

        init();


        con = new ConnectionDetector(this, this);
        con.isConnectingToInternet();

        serviceScheduler = ServiceScheduler.newInstance(this);

        //-------- admob integration
//        new BaseApp().bannerAd(this);
//        AdRequest adRequest = new AdRequest.Builder()
//                .addTestDevice("9739E8EAFF4E19B64944B72F568F8E47")
//                .build();
//        mAdMobAdView.loadAd(adRequest);


    }

    private void init() {
        //----- inits
        Title_text = findViewById(R.id.Title_text);
        timer_title = findViewById(R.id.timer_title);
        Date = findViewById(R.id.Date);
        //---- first country
        first_country_flag = findViewById(R.id.first_country_flag);
        first_country_name = findViewById(R.id.first_country_name);
        //---- second country
        second_country_flag = findViewById(R.id.second_country_flag);
        second_country_name = findViewById(R.id.second_country_name);
        //----- count down
        count_down_time = findViewById(R.id.count_down_time);

//        mAdMobAdView = findViewById(R.id.admob_adview);
    }

    public void onBackPressed() {
        if (drawer != null && drawer.isDrawerOpen()) {
            drawer.closeDrawer();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.button1 :
                startActivity(new Intent(context, TeamListActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                break;
            case R.id.button2 :
                startActivity(new Intent(context, Schedule.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                break;
            case R.id.button3 :
                startActivity(new Intent(context, PointTableGroupActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                break;
            case R.id.button4 :
                startActivity(new Intent(context, LiveMatchActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                break;
            case R.id.button5 :
//                startActivity(new Intent(context, LiveMatchActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                break;
            case R.id.button6 :
                startActivity(new Intent(context, LiveTvActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
                break;
        }
    }

    @Override
    public void onSuccess(CountDown data) {
        showLog(data.getItems().get(0).getImage());
//        new AppPreferences(this).setTimeLong(Long.parseLong(data.getItems().get(0).getApk()));
        loadingDialog.dismiss();
    }

    @Override
    public void onError(Throwable th) {
        showLog(th.getMessage());
        loadingDialog.dismiss();
    }

    private BroadcastReceiver br = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            updateGUI(intent);
        }
    };

    @Override
    protected void onResume() {
        super.onResume();
//        registerReceiver(br, new IntentFilter(TimerBroadcastService.COUNTDOWN_BR));
//        showLog("Registered broacast receiver");

        if (serviceScheduler.isEnabled()) {
            showLog("success result code");
        } else {
            showAlertDialog("Network is not Available!");
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
//        unregisterReceiver(br);
//        showLog("Unregistered broacast receiver");
    }

    @Override
    protected void onStop() {
//        try {
//            unregisterReceiver(br);
//        } catch (Exception e) {
//            // Receiver was probably already stopped in onPause()
//        }
        super.onStop();
    }

    @Override
    protected void onDestroy() {
//        stopService(new Intent(this, TimerBroadcastService.class));
//        showLog("Stopped service");
//        mGcmNetworkManager.cancelAllTasks(ConnectionService.class);
        super.onDestroy();
    }


    private void updateGUI(Intent intent) {
        if (intent.getExtras() != null) {
            long millisUntilFinished = intent.getLongExtra("countdown", 0);
            showLog("Countdown seconds remaining: " +  millisUntilFinished / 1000);
        }
    }

    @Override
    public void onClickContinue() {

    }

    @Override
    public void onClickFinish() {

    }

    @Override
    public void onClickWifiCon() {

    }

    @Override
    public void onConnectionSuccess() {
        showLog("Connection success");
    }

    @Override
    public void onConnectionFail(String errorMsg) {
        showLog(errorMsg);
        showAlertDialog(errorMsg);
    }

    private void showAlertDialog(String errorMsg) {
        FragmentManager fm = getSupportFragmentManager();
        NoInternateAlert alertDialog = new NoInternateAlert("Info", errorMsg, this);
        alertDialog.show(fm, "fragment_alert");
    }
}
