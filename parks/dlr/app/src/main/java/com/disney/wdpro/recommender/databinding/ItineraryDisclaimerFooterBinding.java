package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryDisclaimerFooterBinding implements a {
    public final TextView disclaimerFooterIcon;
    public final ImageView disclaimerFooterImage;
    public final TextView disclaimerFooterText;
    private final ConstraintLayout rootView;

    private ItineraryDisclaimerFooterBinding(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2) {
        this.rootView = constraintLayout;
        this.disclaimerFooterIcon = textView;
        this.disclaimerFooterImage = imageView;
        this.disclaimerFooterText = textView2;
    }

    public static ItineraryDisclaimerFooterBinding bind(View view) {
        int i = R.id.disclaimer_footer_icon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.disclaimer_footer_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.disclaimer_footer_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new ItineraryDisclaimerFooterBinding((ConstraintLayout) view, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryDisclaimerFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryDisclaimerFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_disclaimer_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
