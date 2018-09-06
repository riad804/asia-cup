package tech.iotait.asiacup.adapters;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;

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
}
