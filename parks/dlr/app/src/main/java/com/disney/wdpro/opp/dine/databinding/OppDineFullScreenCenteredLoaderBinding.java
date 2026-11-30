package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineFullScreenCenteredLoaderBinding implements a {
    private final Loader rootView;

    private OppDineFullScreenCenteredLoaderBinding(Loader loader) {
        this.rootView = loader;
    }

    public static OppDineFullScreenCenteredLoaderBinding bind(View view) {
        if (view != null) {
            return new OppDineFullScreenCenteredLoaderBinding((Loader) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineFullScreenCenteredLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineFullScreenCenteredLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_full_screen_centered_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Loader getRoot() {
        return this.rootView;
    }
}
