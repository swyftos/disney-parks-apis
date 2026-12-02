package com.disney.cruise.disneycruise.adapters;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.disney.cruise.disneycruise.fragments.FinderTabFragment;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class FinderTabPagerAdapter extends FragmentStatePagerAdapter {
    private List<Filter> filters;
    private ScheduleElement scheduleElement;

    public FinderTabPagerAdapter(FragmentManager fm, ScheduleElement scheduleElement) {
        super(fm);
        this.filters = new ArrayList();
        this.scheduleElement = scheduleElement;
    }

    public Fragment getItem(int position) {
        return FinderTabFragment.INSTANCE.newInstance(this.filters.get(position), this.scheduleElement);
    }

    public int getCount() {
        return this.filters.size();
    }

    public CharSequence getPageTitle(int position) {
        return this.filters.get(position).getName();
    }

    public void setFilters(List<Filter> filters) {
        this.filters = filters;
        notifyDataSetChanged();
    }
}
