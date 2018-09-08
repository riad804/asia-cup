package tech.iotait.asiacup.adapters;

import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;

import java.util.ArrayList;

import tech.iotait.asiacup.fragments.player_details.BattingFragment;
import tech.iotait.asiacup.fragments.player_details.BowlingFragment;
import tech.iotait.asiacup.fragments.player_details.CarrierFragment;
import tech.iotait.asiacup.fragments.player_details.InfoFragment;

public class PlayerInfoAdapter extends FragmentStatePagerAdapter {
    int mNumOfTabs;
    ArrayList<Integer> pidIds;

    public PlayerInfoAdapter(FragmentManager fm, int NumOfTabs, ArrayList<Integer> pidIds) {
        super(fm);
        this.mNumOfTabs = NumOfTabs;
        this.pidIds = pidIds;
    }

    @Override
    public Fragment getItem(int position) {

        switch (position) {
            case 0:
                InfoFragment tab1 = new InfoFragment();
                return tab1;
            case 1:
                BattingFragment tab2 = new BattingFragment();
                return tab2;
            case 2:
                BowlingFragment tab3 = new BowlingFragment();
                return tab3;
            case 3:
                CarrierFragment tab4 = new CarrierFragment();
                return tab4;
            default:
                return null;
        }
    }

    @Override
    public int getCount() {
        return mNumOfTabs;
    }
}
