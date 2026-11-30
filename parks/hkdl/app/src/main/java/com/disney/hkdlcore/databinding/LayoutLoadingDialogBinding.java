package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.hkdlcore.R;
import com.disney.wdpro.support.widget.Loader;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LayoutLoadingDialogBinding implements a {
    public final Loader loader;
    private final RelativeLayout rootView;

    private LayoutLoadingDialogBinding(RelativeLayout relativeLayout, Loader loader) {
        this.rootView = relativeLayout;
        this.loader = loader;
    }

    public static LayoutLoadingDialogBinding bind(View view) {
        int i = R.id.loader;
        Loader loaderA = b.a(view, i);
        if (loaderA != null) {
            return new LayoutLoadingDialogBinding((RelativeLayout) view, loaderA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutLoadingDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutLoadingDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_loading_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
