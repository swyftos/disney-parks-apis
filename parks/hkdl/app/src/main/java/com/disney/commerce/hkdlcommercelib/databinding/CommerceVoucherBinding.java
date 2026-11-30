package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.material.tabs.TabLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceVoucherBinding implements a {
    public final HyperionButton applyVoucher;
    private final LinearLayout rootView;
    public final TextView selectedVoucherLabel;
    public final LinearLayout stickyBottomContainer;
    public final View stickyBottomDivider;
    public final TabLayout tabLayout;
    public final HKDLToolbar toolBar;
    public final ViewPager2 viewPager;

    private CommerceVoucherBinding(LinearLayout linearLayout, HyperionButton hyperionButton, TextView textView, LinearLayout linearLayout2, View view, TabLayout tabLayout, HKDLToolbar hKDLToolbar, ViewPager2 viewPager2) {
        this.rootView = linearLayout;
        this.applyVoucher = hyperionButton;
        this.selectedVoucherLabel = textView;
        this.stickyBottomContainer = linearLayout2;
        this.stickyBottomDivider = view;
        this.tabLayout = tabLayout;
        this.toolBar = hKDLToolbar;
        this.viewPager = viewPager2;
    }

    public static CommerceVoucherBinding bind(View view) {
        View viewA;
        TabLayout tabLayoutA;
        ViewPager2 viewPager2A;
        int i = R.id.applyVoucher;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.selectedVoucherLabel;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.stickyBottomContainer;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (viewA = b.a(view, (i = R.id.stickyBottomDivider))) != null && (tabLayoutA = b.a(view, (i = R.id.tabLayout))) != null) {
                    i = R.id.toolBar;
                    HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                    if (hKDLToolbar != null && (viewPager2A = b.a(view, (i = R.id.viewPager))) != null) {
                        return new CommerceVoucherBinding((LinearLayout) view, hyperionButtonA, textView, linearLayout, viewA, tabLayoutA, hKDLToolbar, viewPager2A);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceVoucherBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceVoucherBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_voucher, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
