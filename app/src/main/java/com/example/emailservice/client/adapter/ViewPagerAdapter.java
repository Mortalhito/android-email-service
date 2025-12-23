package com.example.emailservice.client.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.emailservice.client.fragments.BatchSendFragment;
import com.example.emailservice.client.fragments.SingleSendFragment;
import com.example.emailservice.client.fragments.ValidateFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {

    private static final int TAB_COUNT = 3;

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new SingleSendFragment();
            case 1:
                return new BatchSendFragment();
            case 2:
                return new ValidateFragment();
            default:
                return new SingleSendFragment();
        }
    }

    @Override
    public int getItemCount() {
        return TAB_COUNT;
    }
}