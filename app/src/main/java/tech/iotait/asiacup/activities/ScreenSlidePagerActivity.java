package tech.iotait.asiacup.activities;

import android.support.v4.app.FragmentActivity;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;

import java.util.ArrayList;

import tech.iotait.asiacup.R;
import tech.iotait.asiacup.adapters.ScreenSlidePagerAdapter;
import tech.iotait.asiacup.fragments.ProfileFragment;
import tech.iotait.asiacup.interfaces.FragmentDataPassing;

public class ScreenSlidePagerActivity extends FragmentActivity implements ViewPager.OnPageChangeListener {
    private int position;
    private int num_pages;
    private ViewPager mPager;
    private PagerAdapter mPagerAdapter;

    private ArrayList<String> names;
    private ArrayList<String> urls;
    private ArrayList<Integer> pidIds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen_slide_pager);

        position = getIntent().getExtras().getInt("position", 0);
        num_pages = getIntent().getExtras().getInt("pages", 0);
        names = getIntent().getExtras().getStringArrayList("names");
        urls = getIntent().getExtras().getStringArrayList("urls");
        pidIds = getIntent().getExtras().getIntegerArrayList("pidIds");

        // Instantiate a ViewPager and a PagerAdapter.
        mPager = (ViewPager) findViewById(R.id.pager);
        mPagerAdapter = new ScreenSlidePagerAdapter(getSupportFragmentManager(), num_pages, names, urls, pidIds);
        mPager.setOffscreenPageLimit(1);
        mPager.setAdapter(mPagerAdapter);
        mPager.setCurrentItem(position);

        mPager.addOnPageChangeListener(this);
    }


    @Override
    public void onBackPressed() {
        if (mPager.getCurrentItem() == 0) {
            // If the user is currently looking at the first step, allow the system to handle the
            // Back button. This calls finish() on this activity and pops the back stack.
            super.onBackPressed();
        } else {
            // Otherwise, select the previous step.
            mPager.setCurrentItem(mPager.getCurrentItem() - 1);
        }
    }

    @Override
    public void onPageScrolled(int i, float v, int i1) {
//        Toast.makeText(this, "Selected page position: " + position, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onPageSelected(int i) {

    }

    @Override
    public void onPageScrollStateChanged(int i) {

    }
}
