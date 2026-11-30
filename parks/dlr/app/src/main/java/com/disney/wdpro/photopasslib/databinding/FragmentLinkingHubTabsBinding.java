package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.widget.tabs.DisneyHeaderTabLayout;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragmentLinkingHubTabsBinding implements a {
    public final DisneyHeaderTabLayout ppDisneyTabLayout;
    private final DisneyHeaderTabLayout rootView;

    private FragmentLinkingHubTabsBinding(DisneyHeaderTabLayout disneyHeaderTabLayout, DisneyHeaderTabLayout disneyHeaderTabLayout2) {
        this.rootView = disneyHeaderTabLayout;
        this.ppDisneyTabLayout = disneyHeaderTabLayout2;
    }

    public static FragmentLinkingHubTabsBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        DisneyHeaderTabLayout disneyHeaderTabLayout = (DisneyHeaderTabLayout) view;
        return new FragmentLinkingHubTabsBinding(disneyHeaderTabLayout, disneyHeaderTabLayout);
    }

    public static FragmentLinkingHubTabsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLinkingHubTabsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_linking_hub_tabs, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public DisneyHeaderTabLayout getRoot() {
        return this.rootView;
    }
}
