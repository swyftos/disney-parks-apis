package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqActivityMainBinding implements a {
    public final FrameLayout fragmentContainer;
    private final RelativeLayout rootView;
    public final SnowballHeader snowballHeader;

    private VqActivityMainBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, SnowballHeader snowballHeader) {
        this.rootView = relativeLayout;
        this.fragmentContainer = frameLayout;
        this.snowballHeader = snowballHeader;
    }

    public static VqActivityMainBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout == null || (snowballHeaderA = b.a(view, (i = R.id.snowballHeader))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new VqActivityMainBinding((RelativeLayout) view, frameLayout, snowballHeaderA);
    }

    public static VqActivityMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqActivityMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
