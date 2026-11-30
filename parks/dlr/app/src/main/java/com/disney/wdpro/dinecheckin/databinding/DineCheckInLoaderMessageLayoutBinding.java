package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.support.widget.Loader;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInLoaderMessageLayoutBinding implements a {
    public final Loader loaderMessage;
    private final Loader rootView;

    private DineCheckInLoaderMessageLayoutBinding(Loader loader, Loader loader2) {
        this.rootView = loader;
        this.loaderMessage = loader2;
    }

    public static DineCheckInLoaderMessageLayoutBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Loader loader = (Loader) view;
        return new DineCheckInLoaderMessageLayoutBinding(loader, loader);
    }

    public static DineCheckInLoaderMessageLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInLoaderMessageLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_loader_message_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Loader getRoot() {
        return this.rootView;
    }
}
