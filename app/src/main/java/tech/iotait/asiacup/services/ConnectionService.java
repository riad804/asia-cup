package tech.iotait.asiacup.services;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.IBinder;
import android.os.Messenger;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;

import com.google.android.gms.gcm.GcmNetworkManager;
import com.google.android.gms.gcm.GcmTaskService;
import com.google.android.gms.gcm.PeriodicTask;
import com.google.android.gms.gcm.TaskParams;

public class ConnectionService extends GcmTaskService {
    private static final String TAG = ConnectionService.class.getCanonicalName();

    private ServiceScheduler serviceScheduler;


    public ConnectionService() {
    }

    @Override
    public void onCreate() {
        super.onCreate();
        serviceScheduler = ServiceScheduler.newInstance(this);
    }

    @Override
    public int onRunTask(TaskParams taskParams) {
        Log.i("GcmTasks", "onRunTask");
        serviceScheduler.scheduleService();
        return GcmNetworkManager.RESULT_SUCCESS;
    }
    @Override
    public void onDestroy() {
        serviceScheduler = null;
        super.onDestroy();
    }
}
