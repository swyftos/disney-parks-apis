package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqCommonBarcodePeekviewBinding implements a {
    public final ImageView barcodeImageView;
    public final TextView guestNameTextView;
    public final TextView instructionalTextView;
    private final ConstraintLayout rootView;

    private VqCommonBarcodePeekviewBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.barcodeImageView = imageView;
        this.guestNameTextView = textView;
        this.instructionalTextView = textView2;
    }

    public static VqCommonBarcodePeekviewBinding bind(View view) {
        int i = R.id.barcodeImageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.guestNameTextView;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.instructionalTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new VqCommonBarcodePeekviewBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqCommonBarcodePeekviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqCommonBarcodePeekviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_common_barcode_peekview, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
