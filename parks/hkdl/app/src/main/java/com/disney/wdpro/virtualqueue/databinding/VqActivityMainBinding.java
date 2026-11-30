package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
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
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.snowballHeader;
            SnowballHeader snowballHeader = (SnowballHeader) b.a(view, i);
            if (snowballHeader != null) {
                return new VqActivityMainBinding((RelativeLayout) view, frameLayout, snowballHeader);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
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
