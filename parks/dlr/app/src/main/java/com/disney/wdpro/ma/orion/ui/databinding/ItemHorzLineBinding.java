package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ItemHorzLineBinding implements a {
    private final View rootView;
    public final View vwHorzLine;

    private ItemHorzLineBinding(View view, View view2) {
        this.rootView = view;
        this.vwHorzLine = view2;
    }

    public static ItemHorzLineBinding bind(View view) {
        if (view != null) {
            return new ItemHorzLineBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    public static ItemHorzLineBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static ItemHorzLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_horz_line, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
