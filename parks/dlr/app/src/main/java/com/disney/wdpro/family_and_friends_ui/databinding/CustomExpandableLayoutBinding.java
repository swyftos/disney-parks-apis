package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class CustomExpandableLayoutBinding implements a {
    public final FrameLayout expandableLayoutContainer;
    private final FrameLayout rootView;

    private CustomExpandableLayoutBinding(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.expandableLayoutContainer = frameLayout2;
    }

    public static CustomExpandableLayoutBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) view;
        return new CustomExpandableLayoutBinding(frameLayout, frameLayout);
    }

    public static CustomExpandableLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomExpandableLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_expandable_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
