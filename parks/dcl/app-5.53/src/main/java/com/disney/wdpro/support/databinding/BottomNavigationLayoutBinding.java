package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class BottomNavigationLayoutBinding implements ViewBinding {
    public final TabLayout bottomTabBar;
    private final LinearLayout rootView;

    private BottomNavigationLayoutBinding(LinearLayout rootView, TabLayout bottomTabBar) {
        this.rootView = rootView;
        this.bottomTabBar = bottomTabBar;
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static BottomNavigationLayoutBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R$layout.bottom_navigation_layout, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomNavigationLayoutBinding bind(View rootView) {
        int i = R$id.bottomTabBar;
        TabLayout tabLayoutFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (tabLayoutFindChildViewById != null) {
            return new BottomNavigationLayoutBinding((LinearLayout) rootView, tabLayoutFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
