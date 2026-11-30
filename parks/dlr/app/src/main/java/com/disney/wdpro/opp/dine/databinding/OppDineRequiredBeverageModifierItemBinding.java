package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRequiredBeverageModifierItemBinding implements a {
    public final RadioGroup containerModifiers;
    private final LinearLayout rootView;
    public final TextView textTitle;

    private OppDineRequiredBeverageModifierItemBinding(LinearLayout linearLayout, RadioGroup radioGroup, TextView textView) {
        this.rootView = linearLayout;
        this.containerModifiers = radioGroup;
        this.textTitle = textView;
    }

    public static OppDineRequiredBeverageModifierItemBinding bind(View view) {
        int i = R.id.container_modifiers;
        RadioGroup radioGroup = (RadioGroup) b.a(view, i);
        if (radioGroup != null) {
            i = R.id.text_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OppDineRequiredBeverageModifierItemBinding((LinearLayout) view, radioGroup, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRequiredBeverageModifierItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRequiredBeverageModifierItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_required_beverage_modifier_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
