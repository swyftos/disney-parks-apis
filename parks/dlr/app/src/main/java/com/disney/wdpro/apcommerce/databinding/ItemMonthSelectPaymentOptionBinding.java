package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemMonthSelectPaymentOptionBinding implements a {
    public final DisneyCheckBox checkboxAdultAndResident;
    public final LinearLayout layoutDownPayment;
    public final RelativeLayout layoutMonthSelectPayment;
    public final RadioButton radiobuttonMonthPayment;
    private final RelativeLayout rootView;
    public final TextView sectionTitle;
    public final TextView textviewDownPayment;
    public final TextView textviewMonthLongDescription;
    public final TextView textviewMonthPrice;
    public final TextView textviewMonthlyInterest;
    public final View viewTopSeparator;

    private ItemMonthSelectPaymentOptionBinding(RelativeLayout relativeLayout, DisneyCheckBox disneyCheckBox, LinearLayout linearLayout, RelativeLayout relativeLayout2, RadioButton radioButton, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view) {
        this.rootView = relativeLayout;
        this.checkboxAdultAndResident = disneyCheckBox;
        this.layoutDownPayment = linearLayout;
        this.layoutMonthSelectPayment = relativeLayout2;
        this.radiobuttonMonthPayment = radioButton;
        this.sectionTitle = textView;
        this.textviewDownPayment = textView2;
        this.textviewMonthLongDescription = textView3;
        this.textviewMonthPrice = textView4;
        this.textviewMonthlyInterest = textView5;
        this.viewTopSeparator = view;
    }

    public static ItemMonthSelectPaymentOptionBinding bind(View view) {
        View viewA;
        int i = R.id.checkbox_adult_and_resident;
        DisneyCheckBox disneyCheckBoxA = b.a(view, i);
        if (disneyCheckBoxA != null) {
            i = R.id.layout_down_payment;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.layout_month_select_payment;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    i = R.id.radiobutton_month_payment;
                    RadioButton radioButton = (RadioButton) b.a(view, i);
                    if (radioButton != null) {
                        i = R.id.section_title;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            i = R.id.textview_down_payment;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.textview_month_long_description;
                                TextView textView3 = (TextView) b.a(view, i);
                                if (textView3 != null) {
                                    i = R.id.textview_month_price;
                                    TextView textView4 = (TextView) b.a(view, i);
                                    if (textView4 != null) {
                                        i = R.id.textview_monthly_interest;
                                        TextView textView5 = (TextView) b.a(view, i);
                                        if (textView5 != null && (viewA = b.a(view, (i = R.id.view_top_separator))) != null) {
                                            return new ItemMonthSelectPaymentOptionBinding((RelativeLayout) view, disneyCheckBoxA, linearLayout, relativeLayout, radioButton, textView, textView2, textView3, textView4, textView5, viewA);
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

    public static ItemMonthSelectPaymentOptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemMonthSelectPaymentOptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_month_select_payment_option, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
