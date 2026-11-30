package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LoaderArPlusBinding implements a {
    public final ProgressWheel arPlusLoader;
    private final FrameLayout rootView;

    private LoaderArPlusBinding(FrameLayout frameLayout, ProgressWheel progressWheel) {
        this.rootView = frameLayout;
        this.arPlusLoader = progressWheel;
    }

    public static LoaderArPlusBinding bind(View view) {
        int i = R.id.ar_plus_loader;
        ProgressWheel progressWheelA = b.a(view, i);
        if (progressWheelA != null) {
            return new LoaderArPlusBinding((FrameLayout) view, progressWheelA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LoaderArPlusBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LoaderArPlusBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.loader_ar_plus, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
