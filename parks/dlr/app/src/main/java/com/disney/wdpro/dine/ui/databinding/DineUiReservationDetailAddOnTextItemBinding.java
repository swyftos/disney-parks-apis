package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiReservationDetailAddOnTextItemBinding implements a {
    public final TextView clickableSpansDaTextViewLayout;
    private final TextView rootView;

    private DineUiReservationDetailAddOnTextItemBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.clickableSpansDaTextViewLayout = textView2;
    }

    public static DineUiReservationDetailAddOnTextItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new DineUiReservationDetailAddOnTextItemBinding(textView, textView);
    }

    public static DineUiReservationDetailAddOnTextItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiReservationDetailAddOnTextItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_reservation_detail_add_on_text_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
