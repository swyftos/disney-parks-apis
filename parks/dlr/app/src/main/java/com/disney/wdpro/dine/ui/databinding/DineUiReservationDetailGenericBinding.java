package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationDetailGenericBinding implements a {
    public final TextView dineUiGenericMessage;
    private final TextView rootView;

    private DineUiReservationDetailGenericBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.dineUiGenericMessage = textView2;
    }

    public static DineUiReservationDetailGenericBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new DineUiReservationDetailGenericBinding(textView, textView);
    }

    public static DineUiReservationDetailGenericBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationDetailGenericBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_detail_generic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
