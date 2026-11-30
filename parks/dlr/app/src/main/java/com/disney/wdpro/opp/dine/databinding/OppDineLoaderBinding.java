package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineLoaderBinding implements a {
    private final Loader rootView;

    private OppDineLoaderBinding(Loader loader) {
        this.rootView = loader;
    }

    public static OppDineLoaderBinding bind(View view) {
        if (view != null) {
            return new OppDineLoaderBinding((Loader) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Loader getRoot() {
        return this.rootView;
    }
}
