package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceCollectableListCellBinding implements a {
    public final ImageView achievement;
    public final LinearLayout collectablesLayout;
    public final TextView percentTextView;
    public final HyperionButton playButton;
    public final CardView progressBar;
    private final LinearLayout rootView;
    public final ImageView sectionImageView;
    public final TextView sectionName;

    private CommerceCollectableListCellBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView, HyperionButton hyperionButton, CardView cardView, ImageView imageView2, TextView textView2) {
        this.rootView = linearLayout;
        this.achievement = imageView;
        this.collectablesLayout = linearLayout2;
        this.percentTextView = textView;
        this.playButton = hyperionButton;
        this.progressBar = cardView;
        this.sectionImageView = imageView2;
        this.sectionName = textView2;
    }

    public static CommerceCollectableListCellBinding bind(View view) {
        HyperionButton hyperionButtonA;
        CardView cardViewA;
        int i = R.id.achievement;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.collectablesLayout;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.percentTextView;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null && (hyperionButtonA = b.a(view, (i = R.id.playButton))) != null && (cardViewA = b.a(view, (i = R.id.progressBar))) != null) {
                    i = R.id.sectionImageView;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.sectionName;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            return new CommerceCollectableListCellBinding((LinearLayout) view, imageView, linearLayout, textView, hyperionButtonA, cardViewA, imageView2, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceCollectableListCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceCollectableListCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_collectable_list_cell, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
