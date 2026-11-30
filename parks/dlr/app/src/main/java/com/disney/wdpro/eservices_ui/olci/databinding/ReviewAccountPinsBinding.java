package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewAccountPinsBinding implements a {
    public final Group layoutPinsEstablished;
    public final Group layoutPinsNotEstablished;
    private final ConstraintLayout rootView;
    public final AppCompatTextView txtAccountPinInfo;
    public final AppCompatTextView txtAccountPinIntro;
    public final AppCompatTextView txtHotelAccountPinTitle;
    public final TextView txtPinsSet;
    public final AppCompatTextView txtSetPins;

    private ReviewAccountPinsBinding(ConstraintLayout constraintLayout, Group group, Group group2, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, TextView textView, AppCompatTextView appCompatTextView4) {
        this.rootView = constraintLayout;
        this.layoutPinsEstablished = group;
        this.layoutPinsNotEstablished = group2;
        this.txtAccountPinInfo = appCompatTextView;
        this.txtAccountPinIntro = appCompatTextView2;
        this.txtHotelAccountPinTitle = appCompatTextView3;
        this.txtPinsSet = textView;
        this.txtSetPins = appCompatTextView4;
    }

    public static ReviewAccountPinsBinding bind(View view) {
        Group groupA;
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        AppCompatTextView appCompatTextViewA4;
        int i = R.id.layout_pins_established;
        Group groupA2 = b.a(view, i);
        if (groupA2 != null && (groupA = b.a(view, (i = R.id.layout_pins_not_established))) != null && (appCompatTextViewA = b.a(view, (i = R.id.txt_account_pin_info))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.txt_account_pin_intro))) != null && (appCompatTextViewA3 = b.a(view, (i = R.id.txt_hotel_account_pin_title))) != null) {
            i = R.id.txt_pins_set;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (appCompatTextViewA4 = b.a(view, (i = R.id.txt_set_pins))) != null) {
                return new ReviewAccountPinsBinding((ConstraintLayout) view, groupA2, groupA, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3, textView, appCompatTextViewA4);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReviewAccountPinsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReviewAccountPinsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.review_account_pins, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
