package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiPaymentTotalItemBinding implements a {
    public final ConstraintLayout constraintLayout2;
    private final ConstraintLayout rootView;
    public final TextView tvDescription;
    public final TextView tvHeading;
    public final TextView tvTotal;

    private DineUiPaymentTotalItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.constraintLayout2 = constraintLayout2;
        this.tvDescription = textView;
        this.tvHeading = textView2;
        this.tvTotal = textView3;
    }

    public static DineUiPaymentTotalItemBinding bind(View view) {
        int i = R.id.constraintLayout2;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.tv_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tv_heading;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.tv_total;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new DineUiPaymentTotalItemBinding((ConstraintLayout) view, constraintLayoutA, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiPaymentTotalItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiPaymentTotalItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_payment_total_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
