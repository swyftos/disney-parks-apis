package com.disney.cruise.disneycruise.adapters;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.disney.cruise.disneycruise.model.TabInfo;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CategoryAdapter extends FragmentPagerAdapter {
    private List<TabInfo> finderDetailsTabs;

    public CategoryAdapter(FragmentManager fm, List<TabInfo> finderDetailsTabs) {
        super(fm);
        this.finderDetailsTabs = finderDetailsTabs;
    }

    public Fragment getItem(int position) {
        return this.finderDetailsTabs.get(position).getTabFragment();
    }

    public int getCount() {
        return this.finderDetailsTabs.size();
    }

    public CharSequence getPageTitle(int position) {
        return this.finderDetailsTabs.get(position).getTabTitle();
    }
}
