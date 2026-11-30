package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.DinePlanCouponsView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDinePlanCartFooterViewBinding implements a {
    public final TextView oppDineCartFooterAddMoreItems;
    public final RelativeLayout oppDineCartFooterCashContainer;
    public final DinePlanCouponsView oppDineCartFooterDiningPlanContainer;
    public final TextView oppDineCartFooterModifyButton;
    public final TextView oppDineCartFooterReviewOrderButton;
    public final TextView oppDineCartFooterTotalPrice;
    public final TextView oppDineCartFooterTotalPriceCent;
    public final OppDinePlanWarningTwoCouponsViewBinding oppDineCartFooterWarning;
    public final TextView oppDineCartItemSubtotalTitle;
    private final LinearLayout rootView;

    private OppDinePlanCartFooterViewBinding(LinearLayout linearLayout, TextView textView, RelativeLayout relativeLayout, DinePlanCouponsView dinePlanCouponsView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, OppDinePlanWarningTwoCouponsViewBinding oppDinePlanWarningTwoCouponsViewBinding, TextView textView6) {
        this.rootView = linearLayout;
        this.oppDineCartFooterAddMoreItems = textView;
        this.oppDineCartFooterCashContainer = relativeLayout;
        this.oppDineCartFooterDiningPlanContainer = dinePlanCouponsView;
        this.oppDineCartFooterModifyButton = textView2;
        this.oppDineCartFooterReviewOrderButton = textView3;
        this.oppDineCartFooterTotalPrice = textView4;
        this.oppDineCartFooterTotalPriceCent = textView5;
        this.oppDineCartFooterWarning = oppDinePlanWarningTwoCouponsViewBinding;
        this.oppDineCartItemSubtotalTitle = textView6;
    }

    public static OppDinePlanCartFooterViewBinding bind(View view) {
        DinePlanCouponsView dinePlanCouponsViewA;
        View viewA;
        int i = R.id.opp_dine_cart_footer_add_more_items;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_cart_footer_cash_container;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null && (dinePlanCouponsViewA = b.a(view, (i = R.id.opp_dine_cart_footer_dining_plan_container))) != null) {
                i = R.id.opp_dine_cart_footer_modify_button;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.opp_dine_cart_footer_review_order_button;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.opp_dine_cart_footer_total_price;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.opp_dine_cart_footer_total_price_cent;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null && (viewA = b.a(view, (i = R.id.opp_dine_cart_footer_warning))) != null) {
                                OppDinePlanWarningTwoCouponsViewBinding oppDinePlanWarningTwoCouponsViewBindingBind = OppDinePlanWarningTwoCouponsViewBinding.bind(viewA);
                                i = R.id.opp_dine_cart_item_subtotal_title;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    return new OppDinePlanCartFooterViewBinding((LinearLayout) view, textView, relativeLayout, dinePlanCouponsViewA, textView2, textView3, textView4, textView5, oppDinePlanWarningTwoCouponsViewBindingBind, textView6);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePlanCartFooterViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanCartFooterViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_cart_footer_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
