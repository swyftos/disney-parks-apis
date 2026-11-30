package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.OppDineStepperNumberPicker;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineProductQuantityBinding implements a {
    public final TextView oppDineProductQuantityHeader;
    public final OppDineStepperNumberPicker oppDineProductQuantityStepper;
    private final ConstraintLayout rootView;

    private OppDineProductQuantityBinding(ConstraintLayout constraintLayout, TextView textView, OppDineStepperNumberPicker oppDineStepperNumberPicker) {
        this.rootView = constraintLayout;
        this.oppDineProductQuantityHeader = textView;
        this.oppDineProductQuantityStepper = oppDineStepperNumberPicker;
    }

    public static OppDineProductQuantityBinding bind(View view) {
        OppDineStepperNumberPicker oppDineStepperNumberPickerA;
        int i = R.id.opp_dine_product_quantity_header;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (oppDineStepperNumberPickerA = b.a(view, (i = R.id.opp_dine_product_quantity_stepper))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OppDineProductQuantityBinding((ConstraintLayout) view, textView, oppDineStepperNumberPickerA);
    }

    public static OppDineProductQuantityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineProductQuantityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_product_quantity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
