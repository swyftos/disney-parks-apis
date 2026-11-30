package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.disney.wdpro.mmdp.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpImageViewItemBinding implements a {
    public final ImageView heroImageView;
    private final ImageView rootView;

    private MmdpImageViewItemBinding(ImageView imageView, ImageView imageView2) {
        this.rootView = imageView;
        this.heroImageView = imageView2;
    }

    public static MmdpImageViewItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ImageView imageView = (ImageView) view;
        return new MmdpImageViewItemBinding(imageView, imageView);
    }

    public static MmdpImageViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpImageViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_image_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ImageView getRoot() {
        return this.rootView;
    }
}
