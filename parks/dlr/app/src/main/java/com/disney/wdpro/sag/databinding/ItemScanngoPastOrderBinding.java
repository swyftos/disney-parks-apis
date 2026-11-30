package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ItemScanngoPastOrderBinding implements a {
    public final View divider;
    public final TextView location;
    public final TextView orderDate;
    public final TextView orderTotal;
    public final ConstraintLayout orderTotalDetails;
    private final ConstraintLayout rootView;
    public final TextView store;
    public final ConstraintLayout storeContainer;
    public final TextView viewDetails;

    private ItemScanngoPastOrderBinding(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout2, TextView textView4, ConstraintLayout constraintLayout3, TextView textView5) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.location = textView;
        this.orderDate = textView2;
        this.orderTotal = textView3;
        this.orderTotalDetails = constraintLayout2;
        this.store = textView4;
        this.storeContainer = constraintLayout3;
        this.viewDetails = textView5;
    }

    public static ItemScanngoPastOrderBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.location;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.orderDate;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.orderTotal;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null && (constraintLayoutA = b.a(view, (i = R.id.orderTotalDetails))) != null) {
                        i = R.id.store;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null && (constraintLayoutA2 = b.a(view, (i = R.id.storeContainer))) != null) {
                            i = R.id.viewDetails;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                return new ItemScanngoPastOrderBinding((ConstraintLayout) view, viewA, textView, textView2, textView3, constraintLayoutA, textView4, constraintLayoutA2, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemScanngoPastOrderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemScanngoPastOrderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_scanngo_past_order, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
