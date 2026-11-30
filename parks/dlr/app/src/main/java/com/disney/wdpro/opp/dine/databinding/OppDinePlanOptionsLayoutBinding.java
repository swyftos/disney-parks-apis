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
public final class OppDinePlanOptionsLayoutBinding implements a {
    public final View bottomGraySeparator;
    public final RadioGroup containerEntitlement;
    public final TextView dinePlanOptionsTitle;
    private final LinearLayout rootView;

    private OppDinePlanOptionsLayoutBinding(LinearLayout linearLayout, View view, RadioGroup radioGroup, TextView textView) {
        this.rootView = linearLayout;
        this.bottomGraySeparator = view;
        this.containerEntitlement = radioGroup;
        this.dinePlanOptionsTitle = textView;
    }

    public static OppDinePlanOptionsLayoutBinding bind(View view) {
        int i = R.id.bottom_gray_separator;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.container_entitlement;
            RadioGroup radioGroup = (RadioGroup) b.a(view, i);
            if (radioGroup != null) {
                i = R.id.dine_plan_options_title;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new OppDinePlanOptionsLayoutBinding((LinearLayout) view, viewA, radioGroup, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanOptionsLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanOptionsLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_options_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
