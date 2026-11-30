package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentHotPageBinding implements ViewBinding {
    public final AppBarLayout appBarLayout;
    public final AppCompatImageView collapsingImageView;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final LinearLayoutCompat hotPageLinearLayout;
    public final TabLayout hotPageTabLayout;
    public final ViewPager2 hotPageViewPager2;
    public final CoordinatorLayout parentHotContainer;
    private final CoordinatorLayout rootView;
    public final Toolbar toolbar;
    public final AppCompatImageView toolbarBackIcon;
    public final View toolbarBackView;
    public final View toolbarDiver;
    public final View toolbarRightView;

    private FragmentHotPageBinding(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, AppCompatImageView appCompatImageView, CollapsingToolbarLayout collapsingToolbarLayout, LinearLayoutCompat linearLayoutCompat, TabLayout tabLayout, ViewPager2 viewPager2, CoordinatorLayout coordinatorLayout2, Toolbar toolbar, AppCompatImageView appCompatImageView2, View view, View view2, View view3) {
        this.rootView = coordinatorLayout;
        this.appBarLayout = appBarLayout;
        this.collapsingImageView = appCompatImageView;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.hotPageLinearLayout = linearLayoutCompat;
        this.hotPageTabLayout = tabLayout;
        this.hotPageViewPager2 = viewPager2;
        this.parentHotContainer = coordinatorLayout2;
        this.toolbar = toolbar;
        this.toolbarBackIcon = appCompatImageView2;
        this.toolbarBackView = view;
        this.toolbarDiver = view2;
        this.toolbarRightView = view3;
    }

    public static FragmentHotPageBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.appBarLayout;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(view, i);
        if (appBarLayout != null) {
            i = R.id.collapsingImageView;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                i = R.id.collapsingToolbar;
                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ViewBindings.findChildViewById(view, i);
                if (collapsingToolbarLayout != null) {
                    i = R.id.hotPageLinearLayout;
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                    if (linearLayoutCompat != null) {
                        i = R.id.hotPageTabLayout;
                        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                        if (tabLayout != null) {
                            i = R.id.hotPageViewPager2;
                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                            if (viewPager2 != null) {
                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
                                i = R.id.toolbar;
                                Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                                if (toolbar != null) {
                                    i = R.id.toolbarBackIcon;
                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatImageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.toolbarBackView))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.toolbarDiver))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.toolbarRightView))) != null) {
                                        return new FragmentHotPageBinding(coordinatorLayout, appBarLayout, appCompatImageView, collapsingToolbarLayout, linearLayoutCompat, tabLayout, viewPager2, coordinatorLayout, toolbar, appCompatImageView2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentHotPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentHotPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_hot_page, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
