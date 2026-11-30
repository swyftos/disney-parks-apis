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
public final class OppDinePaymentSheetErrorMessageBinding implements a {
    public final TextView oppDinePaymentSheetButton;
    public final TextView oppDinePaymentSheetSubtitle;
    public final TextView oppDinePaymentSheetTitle;
    public final TextView oppDinePaymentSheetWarnIcon;
    private final LinearLayout rootView;

    private OppDinePaymentSheetErrorMessageBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.oppDinePaymentSheetButton = textView;
        this.oppDinePaymentSheetSubtitle = textView2;
        this.oppDinePaymentSheetTitle = textView3;
        this.oppDinePaymentSheetWarnIcon = textView4;
    }

    public static OppDinePaymentSheetErrorMessageBinding bind(View view) {
        int i = R.id.opp_dine_payment_sheet_button;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_payment_sheet_subtitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_payment_sheet_title;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.opp_dine_payment_sheet_warn_icon;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        return new OppDinePaymentSheetErrorMessageBinding((LinearLayout) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDinePaymentSheetErrorMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDinePaymentSheetErrorMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_payment_sheet_error_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
