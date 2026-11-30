package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineProductDisclaimerBinding implements a {
    public final ImageView productDisclaimerIcon;
    public final TextView productDisclaimerMessageTextView;
    public final TextView productDisclaimerTitleTextView;
    private final ConstraintLayout rootView;

    private OppDineProductDisclaimerBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.productDisclaimerIcon = imageView;
        this.productDisclaimerMessageTextView = textView;
        this.productDisclaimerTitleTextView = textView2;
    }

    public static OppDineProductDisclaimerBinding bind(View view) {
        int i = R.id.product_disclaimer_icon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.product_disclaimer_message_text_view;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.product_disclaimer_title_text_view;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineProductDisclaimerBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineProductDisclaimerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineProductDisclaimerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_product_disclaimer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
