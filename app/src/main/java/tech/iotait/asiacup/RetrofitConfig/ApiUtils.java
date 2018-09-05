package tech.iotait.asiacup.RetrofitConfig;

import tech.iotait.asiacup.utilities.Constants;

public class ApiUtils {
    public static DataApi getBdixappsApi() {
        return RetrofitClient.getRetrofit(Constants.bdixapps).create(DataApi.class);
    }
}
