package com.disney.wdpro.support.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class TabViewPagerAdapter extends FragmentStatePagerAdapter {
    private List<Fragment> fragmentList;
    private List<String> titleList;

    public TabViewPagerAdapter(FragmentManager manager) {
        super(manager);
        this.fragmentList = new ArrayList();
        this.titleList = new ArrayList();
    }

    public Fragment getItem(int position) {
        return this.fragmentList.get(position);
    }

    public int getCount() {
        return this.fragmentList.size();
    }

    public void add(Fragment fragment, String title) {
        this.fragmentList.add(fragment);
        this.titleList.add(title);
    }

    public void clear() {
        this.fragmentList.clear();
        this.titleList.clear();
        notifyDataSetChanged();
    }

    public CharSequence getPageTitle(int position) {
        return this.titleList.get(position);
    }
}
