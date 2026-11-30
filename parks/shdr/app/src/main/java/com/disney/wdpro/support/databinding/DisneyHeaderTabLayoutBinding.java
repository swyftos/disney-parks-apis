package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.tabs.DisneyTabLayout;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DisneyHeaderTabLayoutBinding implements ViewBinding {
    public final AppBarLayout headerContainer;
    private final LinearLayout rootView;
    public final DisneyTabLayout tabContentLayout;
    public final Toolbar toolbar;
    public final TextView toolbarTitle;
    public final ViewPager viewPager;

    private DisneyHeaderTabLayoutBinding(LinearLayout linearLayout, AppBarLayout appBarLayout, DisneyTabLayout disneyTabLayout, Toolbar toolbar, TextView textView, ViewPager viewPager) {
        this.rootView = linearLayout;
        this.headerContainer = appBarLayout;
        this.tabContentLayout = disneyTabLayout;
        this.toolbar = toolbar;
        this.toolbarTitle = textView;
        this.viewPager = viewPager;
    }

    public static DisneyHeaderTabLayoutBinding bind(View view) {
        int i = R.id.header_container;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(view, i);
        if (appBarLayout != null) {
            i = R.id.tab_content_layout;
            DisneyTabLayout disneyTabLayout = (DisneyTabLayout) ViewBindings.findChildViewById(view, i);
            if (disneyTabLayout != null) {
                i = R.id.toolbar;
                Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                if (toolbar != null) {
                    i = R.id.toolbar_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.view_pager;
                        ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, i);
                        if (viewPager != null) {
                            return new DisneyHeaderTabLayoutBinding((LinearLayout) view, appBarLayout, disneyTabLayout, toolbar, textView, viewPager);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DisneyHeaderTabLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DisneyHeaderTabLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.disney_header_tab_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
