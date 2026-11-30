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
public final class OppDinePlanBalanceInfoItemBinding implements a {
    public final TextView dinePlanBalanceDisclaimer;
    public final TextView diningPlansNoticeText;
    public final TextView diningPlansNoticeText2;
    public final TextView diningPlansNoticeTitle;
    public final TextView knowBeforeOrderText;
    public final TextView knowBeforeOrderTitle;
    public final TextView quickServiceMealsText;
    public final TextView quickServiceMealsTitle;
    private final LinearLayout rootView;
    public final TextView snackText;
    public final TextView snackTitle;

    private OppDinePlanBalanceInfoItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        this.rootView = linearLayout;
        this.dinePlanBalanceDisclaimer = textView;
        this.diningPlansNoticeText = textView2;
        this.diningPlansNoticeText2 = textView3;
        this.diningPlansNoticeTitle = textView4;
        this.knowBeforeOrderText = textView5;
        this.knowBeforeOrderTitle = textView6;
        this.quickServiceMealsText = textView7;
        this.quickServiceMealsTitle = textView8;
        this.snackText = textView9;
        this.snackTitle = textView10;
    }

    public static OppDinePlanBalanceInfoItemBinding bind(View view) {
        int i = R.id.dine_plan_balance_disclaimer;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dining_plans_notice_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.dining_plans_notice_text2;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.dining_plans_notice_title;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.know_before_order_text;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.know_before_order_title;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null) {
                                i = R.id.quick_service_meals_text;
                                TextView textView7 = (TextView) b.a(view, i);
                                if (textView7 != null) {
                                    i = R.id.quick_service_meals_title;
                                    TextView textView8 = (TextView) b.a(view, i);
                                    if (textView8 != null) {
                                        i = R.id.snack_text;
                                        TextView textView9 = (TextView) b.a(view, i);
                                        if (textView9 != null) {
                                            i = R.id.snack_title;
                                            TextView textView10 = (TextView) b.a(view, i);
                                            if (textView10 != null) {
                                                return new OppDinePlanBalanceInfoItemBinding((LinearLayout) view, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10);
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

    public static OppDinePlanBalanceInfoItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePlanBalanceInfoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_plan_balance_info_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
