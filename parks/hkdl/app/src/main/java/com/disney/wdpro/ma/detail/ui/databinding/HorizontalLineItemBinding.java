package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class HorizontalLineItemBinding implements a {
    private final View rootView;
    public final View vwHorzLine;

    private HorizontalLineItemBinding(View view, View view2) {
        this.rootView = view;
        this.vwHorzLine = view2;
    }

    public static HorizontalLineItemBinding bind(View view) {
        if (view != null) {
            return new HorizontalLineItemBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    public static HorizontalLineItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static HorizontalLineItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.horizontal_line_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
