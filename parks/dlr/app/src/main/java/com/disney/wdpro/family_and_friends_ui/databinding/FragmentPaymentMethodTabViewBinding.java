package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.family_and_friends_ui.R;
import com.google.android.material.tabs.TabLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentPaymentMethodTabViewBinding implements a {
    public final ViewPager2 paymentMethodPager;
    public final TabLayout paymentMethodTabs;
    private final LinearLayout rootView;

    private FragmentPaymentMethodTabViewBinding(LinearLayout linearLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        this.rootView = linearLayout;
        this.paymentMethodPager = viewPager2;
        this.paymentMethodTabs = tabLayout;
    }

    public static FragmentPaymentMethodTabViewBinding bind(View view) {
        TabLayout tabLayoutA;
        int i = R.id.payment_method_pager;
        ViewPager2 viewPager2A = b.a(view, i);
        if (viewPager2A == null || (tabLayoutA = b.a(view, (i = R.id.payment_method_tabs))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new FragmentPaymentMethodTabViewBinding((LinearLayout) view, viewPager2A, tabLayoutA);
    }

    public static FragmentPaymentMethodTabViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPaymentMethodTabViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_payment_method_tab_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
