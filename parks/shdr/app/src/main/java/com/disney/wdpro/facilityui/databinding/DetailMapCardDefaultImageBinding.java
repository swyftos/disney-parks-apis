package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.widget.CircleImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DetailMapCardDefaultImageBinding implements ViewBinding {
    public final TextView defaultFontImageView;
    public final ImageView defaultImageView;
    public final FrameLayout imageContainer;
    public final CircleImageView imageView;
    private final FrameLayout rootView;

    private DetailMapCardDefaultImageBinding(FrameLayout frameLayout, TextView textView, ImageView imageView, FrameLayout frameLayout2, CircleImageView circleImageView) {
        this.rootView = frameLayout;
        this.defaultFontImageView = textView;
        this.defaultImageView = imageView;
        this.imageContainer = frameLayout2;
        this.imageView = circleImageView;
    }

    public static DetailMapCardDefaultImageBinding bind(View view) {
        int i = R.id.defaultFontImageView;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.defaultImageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = R.id.imageView;
                CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                if (circleImageView != null) {
                    return new DetailMapCardDefaultImageBinding(frameLayout, textView, imageView, frameLayout, circleImageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DetailMapCardDefaultImageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DetailMapCardDefaultImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.detail_map_card_default_image, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
