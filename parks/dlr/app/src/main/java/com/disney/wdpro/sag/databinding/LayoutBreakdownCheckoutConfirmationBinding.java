package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.custom.DisneyUnevenPriceView;
import com.disney.wdpro.sag.common.custom.PaymentBreakdownItemView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class LayoutBreakdownCheckoutConfirmationBinding implements a {
    public final ConstraintLayout breakdownContainer;
    public final PaymentBreakdownItemView breakdownOriginalPrice;
    public final PaymentBreakdownItemView breakdownSubtotal;
    public final PaymentBreakdownItemView breakdownTaxes;
    public final TextView feesLabel;
    public final Flow flowBreakdownPayment;
    public final Flow flowMiscFees;
    public final TextView itemCount;
    public final TextView labelPrices;
    public final TextView labelTotalPaymentDue;
    public final LinearLayout linearStoredValueCards;
    public final LinearLayout orderTotal;
    private final LinearLayout rootView;
    public final TextView textTitlePaymentSummary;
    public final DisneyUnevenPriceView totalDue;
    public final ConstraintLayout totalPaymentDue;

    private LayoutBreakdownCheckoutConfirmationBinding(LinearLayout linearLayout, ConstraintLayout constraintLayout, PaymentBreakdownItemView paymentBreakdownItemView, PaymentBreakdownItemView paymentBreakdownItemView2, PaymentBreakdownItemView paymentBreakdownItemView3, TextView textView, Flow flow, Flow flow2, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView5, DisneyUnevenPriceView disneyUnevenPriceView, ConstraintLayout constraintLayout2) {
        this.rootView = linearLayout;
        this.breakdownContainer = constraintLayout;
        this.breakdownOriginalPrice = paymentBreakdownItemView;
        this.breakdownSubtotal = paymentBreakdownItemView2;
        this.breakdownTaxes = paymentBreakdownItemView3;
        this.feesLabel = textView;
        this.flowBreakdownPayment = flow;
        this.flowMiscFees = flow2;
        this.itemCount = textView2;
        this.labelPrices = textView3;
        this.labelTotalPaymentDue = textView4;
        this.linearStoredValueCards = linearLayout2;
        this.orderTotal = linearLayout3;
        this.textTitlePaymentSummary = textView5;
        this.totalDue = disneyUnevenPriceView;
        this.totalPaymentDue = constraintLayout2;
    }

    public static LayoutBreakdownCheckoutConfirmationBinding bind(View view) {
        Flow flowA;
        Flow flowA2;
        ConstraintLayout constraintLayoutA;
        int i = R.id.breakdownContainer;
        ConstraintLayout constraintLayoutA2 = b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = R.id.breakdownOriginalPrice;
            PaymentBreakdownItemView paymentBreakdownItemView = (PaymentBreakdownItemView) b.a(view, i);
            if (paymentBreakdownItemView != null) {
                i = R.id.breakdownSubtotal;
                PaymentBreakdownItemView paymentBreakdownItemView2 = (PaymentBreakdownItemView) b.a(view, i);
                if (paymentBreakdownItemView2 != null) {
                    i = R.id.breakdownTaxes;
                    PaymentBreakdownItemView paymentBreakdownItemView3 = (PaymentBreakdownItemView) b.a(view, i);
                    if (paymentBreakdownItemView3 != null) {
                        i = R.id.feesLabel;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null && (flowA = b.a(view, (i = R.id.flowBreakdownPayment))) != null && (flowA2 = b.a(view, (i = R.id.flowMiscFees))) != null) {
                            i = R.id.itemCount;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.labelPrices;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.labelTotalPaymentDue;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.linearStoredValueCards;
                                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                        if (linearLayout != null) {
                                            LinearLayout linearLayout2 = (LinearLayout) view;
                                            i = R.id.textTitlePaymentSummary;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                i = R.id.totalDue;
                                                DisneyUnevenPriceView disneyUnevenPriceView = (DisneyUnevenPriceView) b.a(view, i);
                                                if (disneyUnevenPriceView != null && (constraintLayoutA = b.a(view, (i = R.id.totalPaymentDue))) != null) {
                                                    return new LayoutBreakdownCheckoutConfirmationBinding(linearLayout2, constraintLayoutA2, paymentBreakdownItemView, paymentBreakdownItemView2, paymentBreakdownItemView3, textView, flowA, flowA2, textView2, textView3, textView4, linearLayout, linearLayout2, textView5, disneyUnevenPriceView, constraintLayoutA);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutBreakdownCheckoutConfirmationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutBreakdownCheckoutConfirmationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_breakdown_checkout_confirmation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
