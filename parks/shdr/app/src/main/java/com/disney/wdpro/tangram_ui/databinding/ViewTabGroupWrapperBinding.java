package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.notification.CustomizeMarqueeView;
import com.disney.wdpro.tangram_ui.tabGroup.TabGroupCalendarView;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewTabGroupWrapperBinding implements ViewBinding {
    private final LinearLayoutCompat rootView;
    public final TabGroupCalendarView tabGroupCalendarView;
    public final LinearLayoutCompat tabGroupCardLayout;
    public final LinearLayoutCompat tabGroupCardLayoutWrapper;
    public final LinearLayoutCompat tabGroupLayout;
    public final CustomizeMarqueeView tabGroupMarqueeView;
    public final TabLayout tabGroupTabLayout;
    public final View tabGroupViewDividerView;
    public final ViewPager2 tabGroupViewPager2;

    private ViewTabGroupWrapperBinding(LinearLayoutCompat linearLayoutCompat, TabGroupCalendarView tabGroupCalendarView, LinearLayoutCompat linearLayoutCompat2, LinearLayoutCompat linearLayoutCompat3, LinearLayoutCompat linearLayoutCompat4, CustomizeMarqueeView customizeMarqueeView, TabLayout tabLayout, View view, ViewPager2 viewPager2) {
        this.rootView = linearLayoutCompat;
        this.tabGroupCalendarView = tabGroupCalendarView;
        this.tabGroupCardLayout = linearLayoutCompat2;
        this.tabGroupCardLayoutWrapper = linearLayoutCompat3;
        this.tabGroupLayout = linearLayoutCompat4;
        this.tabGroupMarqueeView = customizeMarqueeView;
        this.tabGroupTabLayout = tabLayout;
        this.tabGroupViewDividerView = view;
        this.tabGroupViewPager2 = viewPager2;
    }

    public static ViewTabGroupWrapperBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.tabGroupCalendarView;
        TabGroupCalendarView tabGroupCalendarView = (TabGroupCalendarView) ViewBindings.findChildViewById(view, i);
        if (tabGroupCalendarView != null) {
            i = R.id.tabGroupCardLayout;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R.id.tabGroupCardLayoutWrapper;
                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat2 != null) {
                    LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) view;
                    i = R.id.tabGroupMarqueeView;
                    CustomizeMarqueeView customizeMarqueeView = (CustomizeMarqueeView) ViewBindings.findChildViewById(view, i);
                    if (customizeMarqueeView != null) {
                        i = R.id.tabGroupTabLayout;
                        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                        if (tabLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.tabGroupViewDividerView))) != null) {
                            i = R.id.tabGroupViewPager2;
                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                            if (viewPager2 != null) {
                                return new ViewTabGroupWrapperBinding(linearLayoutCompat3, tabGroupCalendarView, linearLayoutCompat, linearLayoutCompat2, linearLayoutCompat3, customizeMarqueeView, tabLayout, viewFindChildViewById, viewPager2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewTabGroupWrapperBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewTabGroupWrapperBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_tab_group_wrapper, viewGroup, false);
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
