package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.widget.CircleImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ItemPinNotEstablishedBinding implements a {
    public final DisneyCheckBox checkboxUseForEveryone;
    public final CircleImageView imgPinProfilePic;
    public final FloatLabelTextField pin1;
    public final FloatLabelTextField pin2;
    public final View pinsSectionDivider;
    private final ConstraintLayout rootView;
    public final AppCompatTextView txtPinName;
    public final AppCompatTextView txtPinSet;

    private ItemPinNotEstablishedBinding(ConstraintLayout constraintLayout, DisneyCheckBox disneyCheckBox, CircleImageView circleImageView, FloatLabelTextField floatLabelTextField, FloatLabelTextField floatLabelTextField2, View view, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.checkboxUseForEveryone = disneyCheckBox;
        this.imgPinProfilePic = circleImageView;
        this.pin1 = floatLabelTextField;
        this.pin2 = floatLabelTextField2;
        this.pinsSectionDivider = view;
        this.txtPinName = appCompatTextView;
        this.txtPinSet = appCompatTextView2;
    }

    public static ItemPinNotEstablishedBinding bind(View view) {
        CircleImageView circleImageViewA;
        FloatLabelTextField floatLabelTextFieldA;
        FloatLabelTextField floatLabelTextFieldA2;
        View viewA;
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        int i = R.id.checkbox_use_for_everyone;
        DisneyCheckBox disneyCheckBoxA = b.a(view, i);
        if (disneyCheckBoxA == null || (circleImageViewA = b.a(view, (i = R.id.img_pin_profile_pic))) == null || (floatLabelTextFieldA = b.a(view, (i = R.id.pin1))) == null || (floatLabelTextFieldA2 = b.a(view, (i = R.id.pin2))) == null || (viewA = b.a(view, (i = R.id.pins_section_divider))) == null || (appCompatTextViewA = b.a(view, (i = R.id.txt_pin_name))) == null || (appCompatTextViewA2 = b.a(view, (i = R.id.txt_pin_set))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ItemPinNotEstablishedBinding((ConstraintLayout) view, disneyCheckBoxA, circleImageViewA, floatLabelTextFieldA, floatLabelTextFieldA2, viewA, appCompatTextViewA, appCompatTextViewA2);
    }

    public static ItemPinNotEstablishedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemPinNotEstablishedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_pin_not_established, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
