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
public final class CellDefaultImageBinding implements ViewBinding {
    public final TextView defaultImage;
    public final ImageView defaultImageView;
    public final CircleImageView image;
    public final FrameLayout imageContainer;
    private final FrameLayout rootView;

    private CellDefaultImageBinding(FrameLayout frameLayout, TextView textView, ImageView imageView, CircleImageView circleImageView, FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.defaultImage = textView;
        this.defaultImageView = imageView;
        this.image = circleImageView;
        this.imageContainer = frameLayout2;
    }

    public static CellDefaultImageBinding bind(View view) {
        int i = R.id.default_image;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.default_image_view;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.image;
                CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                if (circleImageView != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    return new CellDefaultImageBinding(frameLayout, textView, imageView, circleImageView, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellDefaultImageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellDefaultImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_default_image, viewGroup, false);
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
