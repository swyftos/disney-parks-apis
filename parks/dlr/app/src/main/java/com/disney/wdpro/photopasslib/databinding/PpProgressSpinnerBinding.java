package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PpProgressSpinnerBinding implements a {
    public final ImageView imgSpinner;
    public final ImageView imgSpinnerRing;
    public final TextView loadingMessage;
    private final View rootView;

    private PpProgressSpinnerBinding(View view, ImageView imageView, ImageView imageView2, TextView textView) {
        this.rootView = view;
        this.imgSpinner = imageView;
        this.imgSpinnerRing = imageView2;
        this.loadingMessage = textView;
    }

    public static PpProgressSpinnerBinding bind(View view) {
        int i = R.id.img_spinner;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.img_spinner_ring;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.loading_message;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new PpProgressSpinnerBinding(view, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PpProgressSpinnerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.pp_progress_spinner, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
