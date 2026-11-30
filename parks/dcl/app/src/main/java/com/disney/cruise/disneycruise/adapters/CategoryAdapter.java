package com.disney.cruise.disneycruise.adapters;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.disney.cruise.disneycruise.model.TabInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CategoryAdapter extends FragmentPagerAdapter {
    private List<TabInfo> finderDetailsTabs;

    public CategoryAdapter(FragmentManager fm, List<TabInfo> finderDetailsTabs) {
        super(fm);
        this.finderDetailsTabs = finderDetailsTabs;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int position) {
        return this.finderDetailsTabs.get(position).getTabFragment();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.finderDetailsTabs.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return this.finderDetailsTabs.get(position).getTabTitle();
    }
}
