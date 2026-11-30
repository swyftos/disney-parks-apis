package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderHomeLoaderBinding implements a {
    public final Loader oppHomeScreenLoader;
    private final Loader rootView;

    private MobileOrderHomeLoaderBinding(Loader loader, Loader loader2) {
        this.rootView = loader;
        this.oppHomeScreenLoader = loader2;
    }

    public static MobileOrderHomeLoaderBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Loader loader = (Loader) view;
        return new MobileOrderHomeLoaderBinding(loader, loader);
    }

    public static MobileOrderHomeLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MobileOrderHomeLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mobile_order_home_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Loader getRoot() {
        return this.rootView;
    }
}
