package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.views.NoScrollViewPager;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityMyFavoriteBinding implements ViewBinding {
    public final View dividerView;
    public final Button myFavoriteNoDataButtonGo;
    public final ImageView myFavoriteNoDataImage;
    public final LinearLayoutCompat myFavoriteNoDataLayout;
    public final TextView myFavoriteNoDataText;
    public final PtrBaseContainer refreshLayout;
    private final LinearLayoutCompat rootView;
    public final TabLayout tabLayout;
    public final View titleBar;
    public final NoScrollViewPager viewPager;

    private ActivityMyFavoriteBinding(LinearLayoutCompat linearLayoutCompat, View view, Button button, ImageView imageView, LinearLayoutCompat linearLayoutCompat2, TextView textView, PtrBaseContainer ptrBaseContainer, TabLayout tabLayout, View view2, NoScrollViewPager noScrollViewPager) {
        this.rootView = linearLayoutCompat;
        this.dividerView = view;
        this.myFavoriteNoDataButtonGo = button;
        this.myFavoriteNoDataImage = imageView;
        this.myFavoriteNoDataLayout = linearLayoutCompat2;
        this.myFavoriteNoDataText = textView;
        this.refreshLayout = ptrBaseContainer;
        this.tabLayout = tabLayout;
        this.titleBar = view2;
        this.viewPager = noScrollViewPager;
    }

    public static ActivityMyFavoriteBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.divider_view;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.myFavoriteNoDataButtonGo;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.myFavoriteNoDataImage;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.myFavoriteNoDataLayout;
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                    if (linearLayoutCompat != null) {
                        i = R.id.myFavoriteNoDataText;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.refreshLayout;
                            PtrBaseContainer ptrBaseContainer = (PtrBaseContainer) ViewBindings.findChildViewById(view, i);
                            if (ptrBaseContainer != null) {
                                i = R.id.tabLayout;
                                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                                if (tabLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                                    i = R.id.viewPager;
                                    NoScrollViewPager noScrollViewPager = (NoScrollViewPager) ViewBindings.findChildViewById(view, i);
                                    if (noScrollViewPager != null) {
                                        return new ActivityMyFavoriteBinding((LinearLayoutCompat) view, viewFindChildViewById2, button, imageView, linearLayoutCompat, textView, ptrBaseContainer, tabLayout, viewFindChildViewById, noScrollViewPager);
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

    public static ActivityMyFavoriteBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMyFavoriteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_my_favorite, viewGroup, false);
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
