package tech.iotait.asiacup.preferences;

import android.content.Context;
import android.content.SharedPreferences;

public class AppPreferences {
    private Context context;
    private SharedPreferences preferences;

    //reference preferences
    private static final String PID_ID = "pid_id";
    private static final String COUNTRY = "country";

    public AppPreferences(Context context) {
        this.context = context;
        preferences = context.getSharedPreferences("AsiaCup", Context.MODE_PRIVATE);
    }

    public void setPidId(int id) {
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt(PID_ID, id);
        editor.apply();
        editor.commit();
    }

    public int getPidId() {
        return preferences.getInt(PID_ID, 0);
    }

    public void setCountry(String country) {
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(COUNTRY, country);
        editor.apply();
        editor.commit();
    }

    public String getCountry() {
        return preferences.getString(COUNTRY, "Country");
    }
}
