package tech.iotait.asiacup.activities;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import dmax.dialog.SpotsDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import tech.iotait.asiacup.R;
import tech.iotait.asiacup.adapters.UpcomingMatchAdapter;
import tech.iotait.asiacup.models.model_siam.UpcomingMatchesResponse;
import tech.iotait.asiacup.interfaces.UpcomingMatchesService;

public class Schedule extends AppCompatActivity {
    Context context;
    ListView simpleList;
    //Employee employee =new Employee();
    public static final String  baseUrl="http://score.bdixapps.com/";
    private UpcomingMatchesService service;

    public AlertDialog loadingDialog;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);
        this.context=this;

        loadingDialog = new SpotsDialog.Builder().setContext(this).setTheme(R.style.Custom).build();
        loadingDialog.show();

        simpleList = findViewById(R.id.list);

        Retrofit retrofit=new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory
                        .create()).build();
        service =retrofit.create(UpcomingMatchesService.class);
        Call<UpcomingMatchesResponse> call =service.getAllItems();
        call.enqueue(new Callback<UpcomingMatchesResponse>() {
            @Override
            public void onResponse(Call<UpcomingMatchesResponse> call, Response<UpcomingMatchesResponse> response) {
                if(response.code()==200){
                    UpcomingMatchesResponse items =response.body();

                    UpcomingMatchAdapter upcomingMatchAdapter = new UpcomingMatchAdapter(Schedule.this, items);
                    simpleList.setAdapter(upcomingMatchAdapter);
                    try{

                        loadingDialog.dismiss();
                    }catch (Exception e){
                        loadActivity();

                    }

                }
            }

            @Override
            public void onFailure(Call<UpcomingMatchesResponse> call, Throwable t) {
                loadingDialog.dismiss();
                showToast("Something went wrong");
                loadActivity();

            }
        });


    }

    public void showToast(String msg){
        Toast.makeText(context, msg,
                Toast.LENGTH_LONG).show();
    }

    public void loadActivity(){
        Intent refresh = new Intent(context, HomeActivity.class);
        refresh.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        this.startActivity(refresh);
        this.finish();
    }
}
