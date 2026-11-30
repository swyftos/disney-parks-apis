package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanOptionsDisclaimerLayoutBinding implements a {
    public final TextView dinePlanOptionsDisclaimer;
    private final TextView rootView;

    private OppDinePlanOptionsDisclaimerLayoutBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.dinePlanOptionsDisclaimer = textView2;
    }

    public static OppDinePlanOptionsDisclaimerLayoutBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new OppDinePlanOptionsDisclaimerLayoutBinding(textView, textView);
    }

    public static OppDinePlanOptionsDisclaimerLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanOptionsDisclaimerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_options_disclaimer_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}
