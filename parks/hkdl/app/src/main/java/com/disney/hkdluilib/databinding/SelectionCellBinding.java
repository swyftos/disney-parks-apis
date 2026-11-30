package com.disney.hkdluilib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdluilib.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class SelectionCellBinding implements a {
    public final CardView cardView;
    public final HyperionButton customizeButton;
    public final TextView descTextView;
    private final ConstraintLayout rootView;
    public final CardView selectionCardView;
    public final ImageView selectionImageView;
    public final ImageView tickImageView;
    public final TextView titleTextView;

    private SelectionCellBinding(ConstraintLayout constraintLayout, CardView cardView, HyperionButton hyperionButton, TextView textView, CardView cardView2, ImageView imageView, ImageView imageView2, TextView textView2) {
        this.rootView = constraintLayout;
        this.cardView = cardView;
        this.customizeButton = hyperionButton;
        this.descTextView = textView;
        this.selectionCardView = cardView2;
        this.selectionImageView = imageView;
        this.tickImageView = imageView2;
        this.titleTextView = textView2;
    }

    public static SelectionCellBinding bind(View view) {
        HyperionButton hyperionButtonA;
        CardView cardViewA;
        int i = R.id.cardView;
        CardView cardViewA2 = b.a(view, i);
        if (cardViewA2 != null && (hyperionButtonA = b.a(view, (i = R.id.customizeButton))) != null) {
            i = R.id.descTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (cardViewA = b.a(view, (i = R.id.selectionCardView))) != null) {
                i = R.id.selectionImageView;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.tickImageView;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.titleTextView;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            return new SelectionCellBinding((ConstraintLayout) view, cardViewA2, hyperionButtonA, textView, cardViewA, imageView, imageView2, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SelectionCellBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectionCellBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.selection_cell, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
