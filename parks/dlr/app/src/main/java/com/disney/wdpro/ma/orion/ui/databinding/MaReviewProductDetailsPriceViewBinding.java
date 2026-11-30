package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MaReviewProductDetailsPriceViewBinding implements a {
    public final TextView disclaimerTextView;
    public final ConstraintLayout guestsPriceContainer;
    public final TextView perGuestPriceTextView;
    public final TextView productTypeTextView;
    private final ConstraintLayout rootView;
    public final TextView seeImportantDetailsTextView;
    public final TextView totalPriceTextView;
    public final TextView validOnTextView;

    private MaReviewProductDetailsPriceViewBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.disclaimerTextView = textView;
        this.guestsPriceContainer = constraintLayout2;
        this.perGuestPriceTextView = textView2;
        this.productTypeTextView = textView3;
        this.seeImportantDetailsTextView = textView4;
        this.totalPriceTextView = textView5;
        this.validOnTextView = textView6;
    }

    public static MaReviewProductDetailsPriceViewBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.disclaimerTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (constraintLayoutA = b.a(view, (i = R.id.guestsPriceContainer))) != null) {
            i = R.id.perGuestPriceTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.productTypeTextView;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.seeImportantDetailsTextView;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.totalPriceTextView;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.validOnTextView;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null) {
                                return new MaReviewProductDetailsPriceViewBinding((ConstraintLayout) view, textView, constraintLayoutA, textView2, textView3, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReviewProductDetailsPriceViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewProductDetailsPriceViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_product_details_price_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
