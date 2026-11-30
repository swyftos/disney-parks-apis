package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.mmdp.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDividerBinding implements a {
    public final View divider;
    private final View rootView;

    private MmdpDividerBinding(View view, View view2) {
        this.rootView = view;
        this.divider = view2;
    }

    public static MmdpDividerBinding bind(View view) {
        if (view != null) {
            return new MmdpDividerBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    public static MmdpDividerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static MmdpDividerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_divider, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
