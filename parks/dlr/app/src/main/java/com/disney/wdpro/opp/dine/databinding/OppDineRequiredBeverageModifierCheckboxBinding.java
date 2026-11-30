package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRequiredBeverageModifierCheckboxBinding implements a {
    private final RadioButton rootView;

    private OppDineRequiredBeverageModifierCheckboxBinding(RadioButton radioButton) {
        this.rootView = radioButton;
    }

    public static OppDineRequiredBeverageModifierCheckboxBinding bind(View view) {
        if (view != null) {
            return new OppDineRequiredBeverageModifierCheckboxBinding((RadioButton) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDineRequiredBeverageModifierCheckboxBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRequiredBeverageModifierCheckboxBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_required_beverage_modifier_checkbox, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RadioButton getRoot() {
        return this.rootView;
    }
}
