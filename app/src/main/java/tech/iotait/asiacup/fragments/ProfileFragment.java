package tech.iotait.asiacup.fragments;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.ViewPager;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.content.res.AppCompatResources;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.jakewharton.picasso.OkHttp3Downloader;
import com.mikhaellopez.circularimageview.CircularImageView;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import dmax.dialog.SpotsDialog;
import tech.iotait.asiacup.BaseApp;
import tech.iotait.asiacup.DataRequests.HttpsHelper;
import tech.iotait.asiacup.DataRequests.ResponseCallback;
import tech.iotait.asiacup.R;
import tech.iotait.asiacup.adapters.PlayerInfoAdapter;
import tech.iotait.asiacup.adapters.ScreenSlidePagerAdapter;
import tech.iotait.asiacup.customs.WrapContentViewPager;
import tech.iotait.asiacup.models.player.Players;
import tech.iotait.asiacup.preferences.AppPreferences;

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
    private WrapContentViewPager player_details_pager;

    ArrayList<Integer> pidIds = new ArrayList<Integer>();

    private boolean isFragmentLoaded = false;

    public ProfileFragment(int position, String name, String url) {
        this.position = position;
        this.name = name;
        this.url = url;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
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
        PlayerInfoAdapter adapter = new PlayerInfoAdapter(getChildFragmentManager(), tabLayout.getTabCount());
//        player_details_pager.setOffscreenPageLimit(0);
        player_details_pager.setAdapter(adapter);
        player_details_pager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
//        tabLayout.setupWithViewPager(player_details_pager);

        tabLayout.addOnTabSelectedListener(this);
        tabLayout.getTabAt(0).select();
        if (tabLayout.getTabAt(0).isSelected()){
            setTabBG(
                    R.drawable.tab_background_selected_left,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected
            );
            player_details_pager.setCurrentItem(0);
        }

        Picasso.Builder builder = new Picasso.Builder(context);
        builder.downloader(new OkHttp3Downloader(context));
        if (!url.isEmpty()){
            builder.build().load(url)
                    .placeholder(R.drawable.ic_account_circle)
                    .error(R.drawable.ic_account_circle)
                    .into(player_img);
        }
        player_name.setText(name);

        showToast(name);
        return view;
    }

    @Override
    public void onSuccess(Players data) {
        if (!data.getData().isEmpty()){

//            player_name.setText(data.getData().get(0).getName());

//            pidIds.add(data.getData().get(position).getPid());

            new AppPreferences(context).setPidId(data.getData().get(0).getPid());
            Log.d(TAG(), data.getData().get(0).getFullName());
            Log.d(TAG(), data.getData().get(0).getPid().toString());

            loadingDialog.dismiss();
        } else {
            loadingDialog.dismiss();
            showToast("something wrong!!");
        }
    }

    @Override
    public void onError(Throwable th) {
        loadingDialog.dismiss();
    }

    @Override
    public void onResume() {
        super.onResume();
        player_country.setText(new AppPreferences(context).getCountry());
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        int tabPosition = tabLayout.getSelectedTabPosition();
        if (tabPosition == 0){
            setTabBG(
                    R.drawable.tab_background_selected_left,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected
            );
        } else if (tabPosition == 1){
            setTabBG(
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_selected_mid,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected
            );
        } else if (tabPosition == 2){
            setTabBG(
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_selected_mid,
                    R.drawable.tab_background_unselected
            );
        } else if (tabPosition == 3){
            setTabBG(
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_unselected,
                    R.drawable.tab_background_selected_right
            );
        }
        player_details_pager.setCurrentItem(tab.getPosition());
    }


    @Override
    public void onTabUnselected(TabLayout.Tab tab) {

    }

    @Override
    public void onTabReselected(TabLayout.Tab tab) {

    }

    private void setTabBG(int tab1, int tab2, int tab3, int tab4) {
        ViewGroup tabStrip = (ViewGroup) tabLayout.getChildAt(0);
        View tabView1 = tabStrip.getChildAt(0);
        View tabView2 = tabStrip.getChildAt(1);
        View tabView3 = tabStrip.getChildAt(2);
        View tabView4 = tabStrip.getChildAt(3);

        if (tabView1 != null) {
            ViewCompat.setBackground(tabView1, AppCompatResources.getDrawable(tabView1.getContext(), tab1));
        }
        if (tabView2 != null) {
            ViewCompat.setBackground(tabView2, AppCompatResources.getDrawable(tabView2.getContext(), tab2));
        }
        if (tabView3 != null) {
            ViewCompat.setBackground(tabView3, AppCompatResources.getDrawable(tabView3.getContext(), tab3));
        }
        if (tabView4 != null) {
            ViewCompat.setBackground(tabView4, AppCompatResources.getDrawable(tabView4.getContext(), tab4));
        }
    }
}
