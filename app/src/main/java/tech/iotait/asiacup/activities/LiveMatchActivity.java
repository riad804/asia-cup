package tech.iotait.asiacup.activities;

import android.content.Context;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;

import java.util.Iterator;
import java.util.List;

import dmax.dialog.SpotsDialog;
import retrofit2.Call;
import retrofit2.Callback;
import android.app.AlertDialog;
import android.widget.Toast;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import tech.iotait.asiacup.R;
import tech.iotait.asiacup.activities.HomeActivity;
import tech.iotait.asiacup.adapters.CurrentMatchesAdapter;
import tech.iotait.asiacup.interfaces.CurrentMatchesService;
import tech.iotait.asiacup.models.model_siam.CurrentMatchesResponse;

public class LiveMatchActivity extends AppCompatActivity {

    Context context;
    ListView simpleList;
    public static final String  baseUrl="http://ams.mapps.cricbuzz.com/";
    private CurrentMatchesService service;

    public AlertDialog loadingDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_live_match);

        this.context=this;

        loadingDialog = new SpotsDialog.Builder().setContext(this).setTheme(R.style.Custom).build();
        loadingDialog.show();

        simpleList = findViewById(R.id.list_live_matches);

        Retrofit retrofit=new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory
                        .create()).build();
        service =retrofit.create(CurrentMatchesService.class);
        Call<List<CurrentMatchesResponse>> call =service.getAllItems();
        call.enqueue(new Callback<List<CurrentMatchesResponse>>() {
            @Override
            public void onResponse(Call<List<CurrentMatchesResponse>> call, Response<List<CurrentMatchesResponse>> response) {
                if(response.code()==200){
                    List<CurrentMatchesResponse> items =response.body();


                    if(items.isEmpty()){
                        showToast("No match found!");
                        loadActivity();

                    }
                    else {
                        for (Iterator<CurrentMatchesResponse> iter = items.listIterator(); iter.hasNext(); ) {
                            CurrentMatchesResponse a = iter.next();


                            if (!a.getHeader().getMchState().equals("complete")&&!a.getHeader().getMchState().equals("inprogress")) {
                                iter.remove();
                            }
                        }

                        CurrentMatchesAdapter currentMatchesAdapter = new CurrentMatchesAdapter(context, items);

                        simpleList.setAdapter(currentMatchesAdapter);
                        try{

                            loadingDialog.dismiss();
                        }catch (Exception e){

                            loadActivity();

                        }

                    }





                }
            }

            @Override
            public void onFailure(Call<List<CurrentMatchesResponse>> call, Throwable t) {
                try{
                    showToast("Something went wrong. Check internet connection.");

                    loadingDialog.dismiss();
                    loadActivity();
                }catch (Exception e){
                    loadActivity();

                }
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
