package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineArrivalWindowsLoaderViewBinding implements a {
    public final Loader oppDineArrivalWindowLoader;
    private final Loader rootView;

    private OppDineArrivalWindowsLoaderViewBinding(Loader loader, Loader loader2) {
        this.rootView = loader;
        this.oppDineArrivalWindowLoader = loader2;
    }

    public static OppDineArrivalWindowsLoaderViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Loader loader = (Loader) view;
        return new OppDineArrivalWindowsLoaderViewBinding(loader, loader);
    }

    public static OppDineArrivalWindowsLoaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineArrivalWindowsLoaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_arrival_windows_loader_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Loader getRoot() {
        return this.rootView;
    }
}
