package tech.iotait.asiacup.activities;

import android.app.FragmentTransaction;
import android.os.Handler;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.View;

import tech.iotait.asiacup.R;
import tech.iotait.asiacup.customs.SwipeableViewPager;
import tech.iotait.asiacup.fragments.WebFragment;
import tech.iotait.asiacup.utilities.Constants;

public class LiveTvActivity extends BaseActivity {
    private Fragment f;
    public SwipeableViewPager mViewPager;
    private static final int CONTENT_VIEW_ID = 10101010;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_live_tv);

//        mViewPager = (SwipeableViewPager) findViewById(R.id.pager);
        if (savedInstanceState != null) {
            WebFragment newFragment = new WebFragment();
            FragmentTransaction ft = getFragmentManager().beginTransaction();
            ft.add(R.id.fragment_container, fragment);
            ft.commit();
        }

    }

}
