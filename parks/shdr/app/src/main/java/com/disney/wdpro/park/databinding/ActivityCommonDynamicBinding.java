package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityCommonDynamicBinding implements ViewBinding {
    public final FrameLayout fragmentContainer;
    private final LinearLayoutCompat rootView;
    public final TabLayout tabLayout;
    public final View tabLine;
    public final View titleBar;

    private ActivityCommonDynamicBinding(LinearLayoutCompat linearLayoutCompat, FrameLayout frameLayout, TabLayout tabLayout, View view, View view2) {
        this.rootView = linearLayoutCompat;
        this.fragmentContainer = frameLayout;
        this.tabLayout = tabLayout;
        this.tabLine = view;
        this.titleBar = view2;
    }

    public static ActivityCommonDynamicBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.tab_layout;
            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
            if (tabLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.tab_line))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                return new ActivityCommonDynamicBinding((LinearLayoutCompat) view, frameLayout, tabLayout, viewFindChildViewById, viewFindChildViewById2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityCommonDynamicBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCommonDynamicBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_common_dynamic, viewGroup, false);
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
