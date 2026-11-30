package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.tabs.TabLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ViewMenuPagerLayoutBinding implements a {
    public final LinearLayout linearLayout;
    public final FrameLayout loadingView;
    public final Loader menuLoader;
    private final ConstraintLayout rootView;
    public final View snowballHeaderHr;
    public final TabLayout tabLayout;
    public final LinearLayout viewInternetProblems;
    public final SnowballHeader viewMenuHeader;
    public final TextView viewNoResultsSubtitle;
    public final TextView viewNoResultsTitle;
    public final ViewPager viewPager;

    private ViewMenuPagerLayoutBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, FrameLayout frameLayout, Loader loader, View view, TabLayout tabLayout, LinearLayout linearLayout2, SnowballHeader snowballHeader, TextView textView, TextView textView2, ViewPager viewPager) {
        this.rootView = constraintLayout;
        this.linearLayout = linearLayout;
        this.loadingView = frameLayout;
        this.menuLoader = loader;
        this.snowballHeaderHr = view;
        this.tabLayout = tabLayout;
        this.viewInternetProblems = linearLayout2;
        this.viewMenuHeader = snowballHeader;
        this.viewNoResultsSubtitle = textView;
        this.viewNoResultsTitle = textView2;
        this.viewPager = viewPager;
    }

    public static ViewMenuPagerLayoutBinding bind(View view) {
        Loader loaderA;
        View viewA;
        TabLayout tabLayoutA;
        SnowballHeader snowballHeaderA;
        ViewPager viewPagerA;
        int i = R.id.linearLayout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.loadingView;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (loaderA = b.a(view, (i = R.id.menu_loader))) != null && (viewA = b.a(view, (i = R.id.snowball_header_hr))) != null && (tabLayoutA = b.a(view, (i = R.id.tabLayout))) != null) {
                i = R.id.view_internet_problems;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (snowballHeaderA = b.a(view, (i = R.id.viewMenuHeader))) != null) {
                    i = R.id.view_no_results_subtitle;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.view_no_results_title;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null && (viewPagerA = b.a(view, (i = R.id.viewPager))) != null) {
                            return new ViewMenuPagerLayoutBinding((ConstraintLayout) view, linearLayout, frameLayout, loaderA, viewA, tabLayoutA, linearLayout2, snowballHeaderA, textView, textView2, viewPagerA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewMenuPagerLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMenuPagerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_menu_pager_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
