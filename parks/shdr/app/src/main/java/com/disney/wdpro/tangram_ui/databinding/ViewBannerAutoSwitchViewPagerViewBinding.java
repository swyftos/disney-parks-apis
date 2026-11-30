package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.widget.RoundedConnerConstraintLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewBannerAutoSwitchViewPagerViewBinding implements ViewBinding {
    public final LinearLayout indicatorLayout;
    private final ConstraintLayout rootView;
    public final RoundedConnerConstraintLayout roundedConstraintLayoutView;
    public final ViewPager2 viewPager2;

    private ViewBannerAutoSwitchViewPagerViewBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, RoundedConnerConstraintLayout roundedConnerConstraintLayout, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.indicatorLayout = linearLayout;
        this.roundedConstraintLayoutView = roundedConnerConstraintLayout;
        this.viewPager2 = viewPager2;
    }

    public static ViewBannerAutoSwitchViewPagerViewBinding bind(View view) {
        int i = R.id.indicatorLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.roundedConstraintLayoutView;
            RoundedConnerConstraintLayout roundedConnerConstraintLayout = (RoundedConnerConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (roundedConnerConstraintLayout != null) {
                i = R.id.viewPager2;
                ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                if (viewPager2 != null) {
                    return new ViewBannerAutoSwitchViewPagerViewBinding((ConstraintLayout) view, linearLayout, roundedConnerConstraintLayout, viewPager2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewBannerAutoSwitchViewPagerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewBannerAutoSwitchViewPagerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_banner_auto_switch_view_pager_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
