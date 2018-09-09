package tech.iotait.asiacup;

import android.app.Application;
import android.content.Context;

public class BaseApp extends Application {
    private static BaseApp instance;

    @Override
    public void onCreate() {
        instance = this;
        super.onCreate();
    }

    public static BaseApp getInstance() {
        return instance;
    }

    public static Context getContext(){
        return instance;
    }
}
