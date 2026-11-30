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
public final class OppDineOrderDetailRfpTotalPaymentViewWasabiSummaryBinding implements a {
    public final View divider;
    public final ConstraintLayout oppDineTotalPaymentContainer;
    public final TextView oppDineTotalPaymentCurrency;
    public final TextView oppDineTotalPaymentDollar;
    public final TextView oppDineTotalPaymentDollarCents;
    public final TextView oppDineTotalPaymentDollarSign;
    public final OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding oppDineTotalPaymentEntitlementWarning;
    public final TextView oppDineTotalPaymentTitle;
    private final ConstraintLayout rootView;

    private OppDineOrderDetailRfpTotalPaymentViewWasabiSummaryBinding(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding oppDinePlanWarningTwoCouponsViewReadyForPickUpBinding, TextView textView5) {
        this.rootView = constraintLayout;
        this.divider = view;
        this.oppDineTotalPaymentContainer = constraintLayout2;
        this.oppDineTotalPaymentCurrency = textView;
        this.oppDineTotalPaymentDollar = textView2;
        this.oppDineTotalPaymentDollarCents = textView3;
        this.oppDineTotalPaymentDollarSign = textView4;
        this.oppDineTotalPaymentEntitlementWarning = oppDinePlanWarningTwoCouponsViewReadyForPickUpBinding;
        this.oppDineTotalPaymentTitle = textView5;
    }

    public static OppDineOrderDetailRfpTotalPaymentViewWasabiSummaryBinding bind(View view) {
        View viewA;
        int i = R.id.divider;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.opp_dine_total_payment_currency;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.opp_dine_total_payment_dollar;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.opp_dine_total_payment_dollar_cents;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.opp_dine_total_payment_dollar_sign;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null && (viewA = b.a(view, (i = R.id.opp_dine_total_payment_entitlement_warning))) != null) {
                            OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding oppDinePlanWarningTwoCouponsViewReadyForPickUpBindingBind = OppDinePlanWarningTwoCouponsViewReadyForPickUpBinding.bind(viewA);
                            i = R.id.opp_dine_total_payment_title;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                return new OppDineOrderDetailRfpTotalPaymentViewWasabiSummaryBinding(constraintLayout, viewA2, constraintLayout, textView, textView2, textView3, textView4, oppDinePlanWarningTwoCouponsViewReadyForPickUpBindingBind, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailRfpTotalPaymentViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailRfpTotalPaymentViewWasabiSummaryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_rfp_total_payment_view_wasabi_summary, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
