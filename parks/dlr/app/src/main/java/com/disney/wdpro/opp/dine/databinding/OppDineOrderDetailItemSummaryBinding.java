package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailItemSummaryBinding implements a {
    public final TextView itemSummary;
    public final ConstraintLayout itemSummaryContainer;
    public final TextView packagingSelection;
    private final ConstraintLayout rootView;

    private OppDineOrderDetailItemSummaryBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2) {
        this.rootView = constraintLayout;
        this.itemSummary = textView;
        this.itemSummaryContainer = constraintLayout2;
        this.packagingSelection = textView2;
    }

    public static OppDineOrderDetailItemSummaryBinding bind(View view) {
        int i = R.id.itemSummary;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.packagingSelection;
            TextView textView2 = (TextView) b.a(view, i2);
            if (textView2 != null) {
                return new OppDineOrderDetailItemSummaryBinding(constraintLayout, textView, constraintLayout, textView2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailItemSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailItemSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_item_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
