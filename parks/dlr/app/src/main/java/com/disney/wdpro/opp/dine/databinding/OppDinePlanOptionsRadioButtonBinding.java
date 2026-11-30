package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanOptionsRadioButtonBinding implements a {
    private final RadioButton rootView;

    private OppDinePlanOptionsRadioButtonBinding(RadioButton radioButton) {
        this.rootView = radioButton;
    }

    public static OppDinePlanOptionsRadioButtonBinding bind(View view) {
        if (view != null) {
            return new OppDinePlanOptionsRadioButtonBinding((RadioButton) view);
        }
        throw new NullPointerException("rootView");
    }

    public static OppDinePlanOptionsRadioButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanOptionsRadioButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_options_radio_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RadioButton getRoot() {
        return this.rootView;
    }
}
