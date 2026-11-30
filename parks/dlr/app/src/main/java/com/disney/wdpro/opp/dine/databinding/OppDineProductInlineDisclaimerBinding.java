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
public final class OppDineProductInlineDisclaimerBinding implements a {
    public final ImageView iconImageView;
    public final TextView linkTextView;
    public final TextView messageTextView;
    private final ConstraintLayout rootView;
    public final TextView titleTextView;

    private OppDineProductInlineDisclaimerBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.iconImageView = imageView;
        this.linkTextView = textView;
        this.messageTextView = textView2;
        this.titleTextView = textView3;
    }

    public static OppDineProductInlineDisclaimerBinding bind(View view) {
        int i = R.id.icon_image_view;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.link_text_view;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.message_text_view;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.title_text_view;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppDineProductInlineDisclaimerBinding((ConstraintLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineProductInlineDisclaimerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineProductInlineDisclaimerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_product_inline_disclaimer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
