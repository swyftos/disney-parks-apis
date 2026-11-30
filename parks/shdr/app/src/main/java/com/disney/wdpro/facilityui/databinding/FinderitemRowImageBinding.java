package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.support.views.AnimatedImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowImageBinding implements ViewBinding {
    public final AnimatedImageView finderDetailImage;
    public final TextView finderDetailImagePlaceholderIcon;
    public final TextView finderDetailImagePlaceholderText;
    private final FrameLayout rootView;

    private FinderitemRowImageBinding(FrameLayout frameLayout, AnimatedImageView animatedImageView, TextView textView, TextView textView2) {
        this.rootView = frameLayout;
        this.finderDetailImage = animatedImageView;
        this.finderDetailImagePlaceholderIcon = textView;
        this.finderDetailImagePlaceholderText = textView2;
    }

    public static FinderitemRowImageBinding bind(View view) {
        int i = R.id.finder_detail_image;
        AnimatedImageView animatedImageView = (AnimatedImageView) ViewBindings.findChildViewById(view, i);
        if (animatedImageView != null) {
            i = R.id.finder_detail_image_placeholder_icon;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.finder_detail_image_placeholder_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new FinderitemRowImageBinding((FrameLayout) view, animatedImageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowImageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_image, viewGroup, false);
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
