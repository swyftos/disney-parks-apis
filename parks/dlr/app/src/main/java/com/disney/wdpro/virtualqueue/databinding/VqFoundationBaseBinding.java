package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqFoundationBaseBinding implements a {
    public final VqActivityMainBinding contentContainer;
    private final RelativeLayout rootView;
    public final FrameLayout tabContainer;

    private VqFoundationBaseBinding(RelativeLayout relativeLayout, VqActivityMainBinding vqActivityMainBinding, FrameLayout frameLayout) {
        this.rootView = relativeLayout;
        this.contentContainer = vqActivityMainBinding;
        this.tabContainer = frameLayout;
    }

    public static VqFoundationBaseBinding bind(View view) {
        int i = R.id.content_container;
        View viewA = b.a(view, i);
        if (viewA != null) {
            VqActivityMainBinding vqActivityMainBindingBind = VqActivityMainBinding.bind(viewA);
            int i2 = R.id.tabContainer;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i2);
            if (frameLayout != null) {
                return new VqFoundationBaseBinding((RelativeLayout) view, vqActivityMainBindingBind, frameLayout);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqFoundationBaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqFoundationBaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_foundation_base, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
