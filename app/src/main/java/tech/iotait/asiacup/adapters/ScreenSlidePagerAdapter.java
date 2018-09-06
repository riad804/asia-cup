package tech.iotait.asiacup.adapters;

import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

import tech.iotait.asiacup.fragments.ProfileFragment;

public class ScreenSlidePagerAdapter extends FragmentStatePagerAdapter {
    private int NUM_PAGES;
    private ArrayList<String> names;

    public ScreenSlidePagerAdapter(FragmentManager fm, int num_pages, ArrayList<String> names) {
        super(fm);
        this.NUM_PAGES = num_pages;
        this.names = names;
    }

    @Override
    public Fragment getItem(int position) {
        ProfileFragment profileFragment = new ProfileFragment(position);
        return profileFragment;
    }

    @Override
    public int getCount() {
        return NUM_PAGES;
    }

    @Override
    public int getItemPosition(@NonNull Object object) {
        // this method will be called for every fragment in the ViewPager
        if (object instanceof ProfileFragment) {
            return POSITION_UNCHANGED; // don't force a reload
        } else {
            // POSITION_NONE means something like: this fragment is no longer valid
            // triggering the ViewPager to re-build the instance of this fragment.
            return POSITION_NONE;
        }
    }
}
