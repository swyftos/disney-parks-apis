package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.bottombar.BottomNavigationTabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BaymaxFragmentTabBinding implements ViewBinding {
    public final BottomNavigationTabLayout bottomTabBar;
    public final FrameLayout fragmentContainer;
    private final RelativeLayout rootView;

    private BaymaxFragmentTabBinding(RelativeLayout relativeLayout, BottomNavigationTabLayout bottomNavigationTabLayout, FrameLayout frameLayout) {
        this.rootView = relativeLayout;
        this.bottomTabBar = bottomNavigationTabLayout;
        this.fragmentContainer = frameLayout;
    }

    public static BaymaxFragmentTabBinding bind(View view) {
        int i = R.id.bottomTabBar;
        BottomNavigationTabLayout bottomNavigationTabLayout = (BottomNavigationTabLayout) ViewBindings.findChildViewById(view, i);
        if (bottomNavigationTabLayout != null) {
            i = R.id.fragmentContainer;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                return new BaymaxFragmentTabBinding((RelativeLayout) view, bottomNavigationTabLayout, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static BaymaxFragmentTabBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BaymaxFragmentTabBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.baymax_fragment_tab, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
