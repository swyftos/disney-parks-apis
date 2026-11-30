package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.smed_ui.R;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityLuckyDrawHistoryBinding implements ViewBinding {
    public final ViewPager fragmentViewPager;
    private final LinearLayoutCompat rootView;
    public final View titleBar;
    public final TabLayout topTabLayout;

    private ActivityLuckyDrawHistoryBinding(LinearLayoutCompat linearLayoutCompat, ViewPager viewPager, View view, TabLayout tabLayout) {
        this.rootView = linearLayoutCompat;
        this.fragmentViewPager = viewPager;
        this.titleBar = view;
        this.topTabLayout = tabLayout;
    }

    public static ActivityLuckyDrawHistoryBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.fragmentViewPager;
        ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, i);
        if (viewPager != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
            i = R.id.topTabLayout;
            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
            if (tabLayout != null) {
                return new ActivityLuckyDrawHistoryBinding((LinearLayoutCompat) view, viewPager, viewFindChildViewById, tabLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityLuckyDrawHistoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityLuckyDrawHistoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_lucky_draw_history, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
