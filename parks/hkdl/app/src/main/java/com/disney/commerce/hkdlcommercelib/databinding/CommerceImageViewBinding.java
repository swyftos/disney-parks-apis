package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceImageViewBinding implements a {
    public final ImageView imageView;
    private final ImageView rootView;

    private CommerceImageViewBinding(ImageView imageView, ImageView imageView2) {
        this.rootView = imageView;
        this.imageView = imageView2;
    }

    public static CommerceImageViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ImageView imageView = (ImageView) view;
        return new CommerceImageViewBinding(imageView, imageView);
    }

    public static CommerceImageViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceImageViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_image_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ImageView getRoot() {
        return this.rootView;
    }
}
