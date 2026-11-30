package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.widget.CircleImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ItemPinEstablishedBinding implements a {
    public final CircleImageView imgPinProfilePic;
    private final ConstraintLayout rootView;
    public final AppCompatTextView txtPinName;
    public final AppCompatTextView txtPinSet;
    public final AppCompatTextView txtResetPin;

    private ItemPinEstablishedBinding(ConstraintLayout constraintLayout, CircleImageView circleImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.imgPinProfilePic = circleImageView;
        this.txtPinName = appCompatTextView;
        this.txtPinSet = appCompatTextView2;
        this.txtResetPin = appCompatTextView3;
    }

    public static ItemPinEstablishedBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        int i = R.id.img_pin_profile_pic;
        CircleImageView circleImageViewA = b.a(view, i);
        if (circleImageViewA == null || (appCompatTextViewA = b.a(view, (i = R.id.txt_pin_name))) == null || (appCompatTextViewA2 = b.a(view, (i = R.id.txt_pin_set))) == null || (appCompatTextViewA3 = b.a(view, (i = R.id.txt_reset_pin))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemPinEstablishedBinding((ConstraintLayout) view, circleImageViewA, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3);
    }

    public static ItemPinEstablishedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemPinEstablishedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_pin_established, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
