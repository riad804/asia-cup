package tech.iotait.asiacup.DataRequests;

import android.content.Context;
import android.util.Log;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import tech.iotait.asiacup.RetrofitConfig.ApiUtils;
import tech.iotait.asiacup.RetrofitConfig.DataApi;
import tech.iotait.asiacup.models.countryList.Countries;
import tech.iotait.asiacup.models.countryList.Country;

public class HttpsHelper {
    private Context context;
    private DataApi dataApi;

    public HttpsHelper(Context context) {
        this.context = context;
        dataApi = ApiUtils.getBdixappsApi();
    }

    public void getCountryList(final ResponseCallback<Countries> infoResponseCallback){
        String url = "json/country.json";
        dataApi.getCountryList(url).enqueue(new Callback<Countries>() {
            @Override
            public void onResponse(Call<Countries> call, Response<Countries> response) {
                Log.e("Http", "response res : " + response.toString());
                if (response.isSuccessful()){
                    if (response.code() == 200){
                        infoResponseCallback.onSuccess(response.body());
                    }else {
                        infoResponseCallback.onError(new Exception(response.message()));
                    }
                } else {
                    infoResponseCallback.onError(new Exception(response.message()));
                }
            }

            @Override
            public void onFailure(Call<Countries> call, Throwable t) {
                infoResponseCallback.onError(t);
            }
        });
    }
}
