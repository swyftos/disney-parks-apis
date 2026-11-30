package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.dinecheckin.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInHeaderDividerBinding implements a {
    private final View rootView;

    private DineCheckInHeaderDividerBinding(View view) {
        this.rootView = view;
    }

    public static DineCheckInHeaderDividerBinding bind(View view) {
        if (view != null) {
            return new DineCheckInHeaderDividerBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    public static DineCheckInHeaderDividerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.dine_check_in_header_divider, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
