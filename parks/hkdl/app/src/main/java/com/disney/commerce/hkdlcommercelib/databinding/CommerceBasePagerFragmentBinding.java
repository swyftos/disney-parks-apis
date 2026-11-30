package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.google.android.material.tabs.TabLayout;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceBasePagerFragmentBinding implements a {
    private final LinearLayout rootView;
    public final TabLayout tabLayout;
    public final HKDLToolbar toolBar;
    public final ViewPager2 viewPager;

    private CommerceBasePagerFragmentBinding(LinearLayout linearLayout, TabLayout tabLayout, HKDLToolbar hKDLToolbar, ViewPager2 viewPager2) {
        this.rootView = linearLayout;
        this.tabLayout = tabLayout;
        this.toolBar = hKDLToolbar;
        this.viewPager = viewPager2;
    }

    public static CommerceBasePagerFragmentBinding bind(View view) {
        ViewPager2 viewPager2A;
        int i = R.id.tabLayout;
        TabLayout tabLayoutA = b.a(view, i);
        if (tabLayoutA != null) {
            i = R.id.toolBar;
            HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
            if (hKDLToolbar != null && (viewPager2A = b.a(view, (i = R.id.viewPager))) != null) {
                return new CommerceBasePagerFragmentBinding((LinearLayout) view, tabLayoutA, hKDLToolbar, viewPager2A);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceBasePagerFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceBasePagerFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_base_pager_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
