package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.dine.ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ViewDineUiReservationModifyTimeBinding implements a {
    public final Button rbReservationModifyTime;
    private final Button rootView;

    private ViewDineUiReservationModifyTimeBinding(Button button, Button button2) {
        this.rootView = button;
        this.rbReservationModifyTime = button2;
    }

    public static ViewDineUiReservationModifyTimeBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Button button = (Button) view;
        return new ViewDineUiReservationModifyTimeBinding(button, button);
    }

    public static ViewDineUiReservationModifyTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewDineUiReservationModifyTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_dine_ui_reservation_modify_time, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Button getRoot() {
        return this.rootView;
    }
}
