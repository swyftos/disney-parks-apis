package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.list_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaItemHorzLineBinding implements a {
    private final View rootView;
    public final View vwHorzLine;

    private MaItemHorzLineBinding(View view, View view2) {
        this.rootView = view;
        this.vwHorzLine = view2;
    }

    public static MaItemHorzLineBinding bind(View view) {
        if (view != null) {
            return new MaItemHorzLineBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    public static MaItemHorzLineBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static MaItemHorzLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_item_horz_line, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
