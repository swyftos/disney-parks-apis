package com.disney.wdpro.support.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class d extends l0 {
    private List<Fragment> fragmentList;
    private List<String> titleList;

    public d(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.fragmentList = new ArrayList();
        this.titleList = new ArrayList();
    }

    public void add(Fragment fragment, String str) {
        this.fragmentList.add(fragment);
        this.titleList.add(str);
    }

    public void clear() {
        this.fragmentList.clear();
        this.titleList.clear();
        notifyDataSetChanged();
    }

    public int getCount() {
        return this.fragmentList.size();
    }

    public Fragment getItem(int i) {
        return this.fragmentList.get(i);
    }

    public CharSequence getPageTitle(int i) {
        return this.titleList.get(i);
    }
}
