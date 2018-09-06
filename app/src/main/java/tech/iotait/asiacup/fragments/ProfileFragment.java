package tech.iotait.asiacup.fragments;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.mikhaellopez.circularimageview.CircularImageView;

import dmax.dialog.SpotsDialog;
import tech.iotait.asiacup.DataRequests.HttpsHelper;
import tech.iotait.asiacup.DataRequests.ResponseCallback;
import tech.iotait.asiacup.R;
import tech.iotait.asiacup.adapters.PlayerInfoAdapter;
import tech.iotait.asiacup.models.player.Players;

@SuppressLint("ValidFragment")
public class ProfileFragment extends BaseFragment implements ResponseCallback<Players>, TabLayout.OnTabSelectedListener {
    private Context context;

    private int position;
    private String name;
    private String url;

    private HttpsHelper httpsHelper;
    protected AlertDialog loadingDialog;

    //--------------
    private CircularImageView player_img;
    private TextView player_name;
    private TextView player_country;
    private TabLayout tabLayout;
    private ViewPager player_details_pager;

    public ProfileFragment(int position, String name, String url) {
        this.position = position;
        this.name = name;
        this.url = url;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        this.context = getActivity();

        httpsHelper = new HttpsHelper(context);
        loadingDialog = new SpotsDialog(context, R.style.Custom);

        loadingDialog.show();
        httpsHelper.findPlayer(name, this);


        //----------------
        player_img = view.findViewById(R.id.player_img);
        player_name = view.findViewById(R.id.player_name);
        player_country = view.findViewById(R.id.player_country);

        tabLayout = view.findViewById(R.id.tab_layout);
        tabLayout.addTab(tabLayout.newTab().setText("Info"));
        tabLayout.addTab(tabLayout.newTab().setText("Batting"));
        tabLayout.addTab(tabLayout.newTab().setText("Bowling"));
        tabLayout.addTab(tabLayout.newTab().setText("Carrier"));
        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);

        player_details_pager = view.findViewById(R.id.player_details_pager);
        PlayerInfoAdapter adapter = new PlayerInfoAdapter(getActivity().getSupportFragmentManager(), tabLayout.getTabCount());
        player_details_pager.setAdapter(adapter);
        player_details_pager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        tabLayout.addOnTabSelectedListener(this);

        showToast(name);
        return view;
    }

    @Override
    public void onSuccess(Players data) {
        if (!data.getData().isEmpty()){
            Log.d(TAG(), data.getData().get(0).getFullName());
            Log.d(TAG(), data.getData().get(0).getPid().toString());
            loadingDialog.dismiss();
        } else {
            showToast("something wrong!!");
        }
    }

    @Override
    public void onError(Throwable th) {
        loadingDialog.dismiss();
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
    }

    @Override
    public void onTabUnselected(TabLayout.Tab tab) {

    }

    @Override
    public void onTabReselected(TabLayout.Tab tab) {

    }
}
