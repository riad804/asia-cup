package tech.iotait.asiacup.activities;

import android.app.AlertDialog;
import android.content.Context;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

import dmax.dialog.SpotsDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import tech.iotait.asiacup.DataRequests.HttpsHelper;
import tech.iotait.asiacup.DataRequests.ResponseCallback;
import tech.iotait.asiacup.R;
import tech.iotait.asiacup.RetrofitConfig.DataApi;
import tech.iotait.asiacup.RetrofitConfig.RetrofitClient;
import tech.iotait.asiacup.adapters.CountryListAdapter;
import tech.iotait.asiacup.models.countryList.Countries;
import tech.iotait.asiacup.models.countryList.Country;

public class TeamListActivity extends BaseActivity implements View.OnClickListener {

    private Context context;
    private RecyclerView countryLists;

    private HttpsHelper httpsHelper;
    protected AlertDialog loadingDialog;

    private CountryListAdapter listAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_list);
        this.context = this;

        init();

        countryLists.setHasFixedSize(true);
        countryLists.setLayoutManager(new LinearLayoutManager(this));

        httpsHelper = new HttpsHelper(this);
        loadingDialog = new SpotsDialog(this, R.style.Custom);
        httpsHelper = new HttpsHelper(this);

        loadingDialog.show();
        httpsHelper.getCountryList(new ResponseCallback<Countries>() {
            @Override
            public void onSuccess(Countries data) {
                Log.d(TAG(), data.getCountries().toString());
                generateDataList(data);
                loadingDialog.dismiss();
            }

            @Override
            public void onError(Throwable th) {
                loadingDialog.dismiss();
                showToast("Something went wrong...");
            }
        });
    }

    private void init() {
        countryLists = findViewById(R.id.countryLists);
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    public void onClick(View v) {
        //
    }

    private void generateDataList(Countries countries) {
        listAdapter = new CountryListAdapter(context, countries.getCountries());
        countryLists.setAdapter(listAdapter);
    }
}
