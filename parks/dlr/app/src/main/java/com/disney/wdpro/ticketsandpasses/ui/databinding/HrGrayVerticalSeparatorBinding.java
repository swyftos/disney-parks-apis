package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class HrGrayVerticalSeparatorBinding implements a {
    private final View rootView;
    public final View verticalSeparator;

    private HrGrayVerticalSeparatorBinding(View view, View view2) {
        this.rootView = view;
        this.verticalSeparator = view2;
    }

    public static HrGrayVerticalSeparatorBinding bind(View view) {
        if (view != null) {
            return new HrGrayVerticalSeparatorBinding(view, view);
        }
        throw new NullPointerException("rootView");
    }

    public static HrGrayVerticalSeparatorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public View getRoot() {
        return this.rootView;
    }

    public static HrGrayVerticalSeparatorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.hr_gray_vertical_separator, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }
}
