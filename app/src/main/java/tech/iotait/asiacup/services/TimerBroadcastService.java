//package tech.iotait.asiacup.services;
//
//import android.app.Notification;
//import android.app.PendingIntent;
//import android.app.Service;
//import android.content.Context;
//import android.content.Intent;
//import android.os.CountDownTimer;
//import android.os.IBinder;
//import android.support.v4.app.NotificationCompat;
//import android.util.Log;
//
//import tech.iotait.asiacup.R;
//import tech.iotait.asiacup.activities.HomeActivity;
//import tech.iotait.asiacup.preferences.AppPreferences;
//
//public class TimerBroadcastService extends Service {
//
//    private final static String TAG = "BroadcastService";
//
//    public static final String ACTION_START_SERVICE = "tech.iotait.asiacup.services.start_service";
//    public static final String COUNTDOWN_BR = "tech.iotait.asiacup.services.countdown_br";
//    public static final String ACTION_MAIN = "tech.iotait.asiacup.services.notification";
//    static final int NOTIFICATION_ID = 540;
//
//    Intent bi = new Intent(COUNTDOWN_BR);
//
//    CountDownTimer countDownTimer = null;
//    public static boolean isServiceRunning = false;
//
//    @Override
//    public void onCreate() {
//        super.onCreate();
//
//        long millisInFuture = new AppPreferences(this).getTimeLong();
//
//        countDownTimer = new CountDownTimer(10000, 1000) {
//            @Override
//            public void onTick(long l) {
//                Log.i(TAG, "Countdown seconds remaining: " + l / 1000);
//                bi.putExtra("countdown", l);
//                sendBroadcast(bi);
//            }
//
//            @Override
//            public void onFinish() {
//                Log.i(TAG, "Timer finished");
//                startServiceWithNotification();
//            }
//        };
//
//        if (!(millisInFuture == 0)){
//            countDownTimer.start();
//            Log.i(TAG, "Starting timer...");
//        } else {
//        }
//
//    }
//
//    @Override
//    public void onDestroy() {
////        countDownTimer.cancel();
////        Log.i(TAG, "Timer cancelled");
//        super.onDestroy();
//    }
//
//    @Override
//    public int onStartCommand(Intent intent, int flags, int startId) {
//        if (intent != null && intent.getAction().equals(ACTION_START_SERVICE)) {
//            startServiceWithNotification();
//        }
//        else stopMyService();
//
//        return START_STICKY;
//    }
//
//    @Override
//    public IBinder onBind(Intent arg0) {
//        return null;
//    }
//
//    public void startServiceWithNotification() {
//        if (isServiceRunning) return;
//        isServiceRunning = true;
//
//        Intent notificationIntent = new Intent(getApplicationContext(), HomeActivity.class);
//        notificationIntent.setAction(ACTION_MAIN);
//        notificationIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//        PendingIntent contentPendingIntent = PendingIntent.getActivity(this, 0, notificationIntent, 0);
//
//        Notification notification = new NotificationCompat.Builder(this)
//                .setContentTitle("Remainder")
//                .setContentText("Some dummy text")
//                .setSmallIcon(R.drawable.ic_account_circle)
//                .setContentIntent(contentPendingIntent)
////                .setOngoing(true)
////                .setDeleteIntent(contentPendingIntent)  // if needed
//                .build();
//        startForeground(NOTIFICATION_ID, notification);
//    }
//
//    public void stopMyService() {
//        stopForeground(true);
//        stopSelf();
//        isServiceRunning = false;
//    }
//}
