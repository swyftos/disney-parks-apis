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
public final class PaymentBreakDownItemViewBinding implements a {
    public final TextView paymentBreakDownItemLabel;
    public final TextView paymentBreakDownItemValue;
    private final ConstraintLayout rootView;

    private PaymentBreakDownItemViewBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.paymentBreakDownItemLabel = textView;
        this.paymentBreakDownItemValue = textView2;
    }

    public static PaymentBreakDownItemViewBinding bind(View view) {
        int i = R.id.paymentBreakDownItemLabel;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.paymentBreakDownItemValue;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new PaymentBreakDownItemViewBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PaymentBreakDownItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaymentBreakDownItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.payment_break_down_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
