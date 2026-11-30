package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.sag.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class FooterScanCheckoutViewBinding implements a {
    public final View accessibilitySubtotalView;
    public final ConstraintLayout bottomContainer;
    public final Button buttonCheckout;
    public final LinearLayout buttonScanItems;
    public final View containerDivider;
    public final Guideline guidelineCheckoutScannerButtons;
    private final ConstraintLayout rootView;
    public final TextView subTotalLabel;
    public final TextView subTotalText;
    public final TextView textButtonScanItems;

    private FooterScanCheckoutViewBinding(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, Button button, LinearLayout linearLayout, View view2, Guideline guideline, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.accessibilitySubtotalView = view;
        this.bottomContainer = constraintLayout2;
        this.buttonCheckout = button;
        this.buttonScanItems = linearLayout;
        this.containerDivider = view2;
        this.guidelineCheckoutScannerButtons = guideline;
        this.subTotalLabel = textView;
        this.subTotalText = textView2;
        this.textButtonScanItems = textView3;
    }

    public static FooterScanCheckoutViewBinding bind(View view) {
        View viewA;
        Guideline guidelineA;
        int i = R.id.accessibilitySubtotalView;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.buttonCheckout;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.buttonScanItems;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (viewA = b.a(view, (i = R.id.containerDivider))) != null && (guidelineA = b.a(view, (i = R.id.guidelineCheckoutScannerButtons))) != null) {
                    i = R.id.subTotalLabel;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.subTotalText;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.textButtonScanItems;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                return new FooterScanCheckoutViewBinding(constraintLayout, viewA2, constraintLayout, button, linearLayout, viewA, guidelineA, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FooterScanCheckoutViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FooterScanCheckoutViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.footer_scan_checkout_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
