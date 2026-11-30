package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanBalanceItemUpdatedBinding implements a {
    private final LinearLayout rootView;
    public final TextView updatedDateText;

    private OppDinePlanBalanceItemUpdatedBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.updatedDateText = textView;
    }

    public static OppDinePlanBalanceItemUpdatedBinding bind(View view) {
        int i = R.id.updated_date_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new OppDinePlanBalanceItemUpdatedBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanBalanceItemUpdatedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanBalanceItemUpdatedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_balance_item_updated, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
