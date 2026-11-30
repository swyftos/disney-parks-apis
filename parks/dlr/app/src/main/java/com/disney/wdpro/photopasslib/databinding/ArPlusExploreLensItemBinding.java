package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArPlusExploreLensItemBinding implements a {
    public final CardView arPlusExploreLensCardPreview;
    public final ConstraintLayout arPlusExploreLensContainer;
    public final ImageView arPlusExploreLensIcon;
    public final TextView arPlusExploreLensLocation;
    public final ImageView arPlusExploreLensOutline;
    public final ImageView arPlusExploreLensPreview;
    public final TextView arPlusExploreLensTitle;
    private final ConstraintLayout rootView;

    private ArPlusExploreLensItemBinding(ConstraintLayout constraintLayout, CardView cardView, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, ImageView imageView2, ImageView imageView3, TextView textView2) {
        this.rootView = constraintLayout;
        this.arPlusExploreLensCardPreview = cardView;
        this.arPlusExploreLensContainer = constraintLayout2;
        this.arPlusExploreLensIcon = imageView;
        this.arPlusExploreLensLocation = textView;
        this.arPlusExploreLensOutline = imageView2;
        this.arPlusExploreLensPreview = imageView3;
        this.arPlusExploreLensTitle = textView2;
    }

    public static ArPlusExploreLensItemBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.ar_plus_explore_lens_card_preview;
        CardView cardViewA = b.a(view, i);
        if (cardViewA != null && (constraintLayoutA = b.a(view, (i = R.id.ar_plus_explore_lens_container))) != null) {
            i = R.id.ar_plus_explore_lens_icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.ar_plus_explore_lens_location;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.ar_plus_explore_lens_outline;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.ar_plus_explore_lens_preview;
                        ImageView imageView3 = (ImageView) b.a(view, i);
                        if (imageView3 != null) {
                            i = R.id.ar_plus_explore_lens_title;
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                return new ArPlusExploreLensItemBinding((ConstraintLayout) view, cardViewA, constraintLayoutA, imageView, textView, imageView2, imageView3, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ArPlusExploreLensItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArPlusExploreLensItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ar_plus_explore_lens_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
