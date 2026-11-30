package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class IncludeTitlebarLeftImageCenterTextBinding implements ViewBinding {
    public final FrameLayout rightBlankView;
    private final RelativeLayout rootView;
    public final ImageView titleBackImageView;
    public final MaterialTextView titleCenterTextView;

    private IncludeTitlebarLeftImageCenterTextBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, ImageView imageView, MaterialTextView materialTextView) {
        this.rootView = relativeLayout;
        this.rightBlankView = frameLayout;
        this.titleBackImageView = imageView;
        this.titleCenterTextView = materialTextView;
    }

    public static IncludeTitlebarLeftImageCenterTextBinding bind(View view) {
        int i = R.id.rightBlankView;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.titleBackImageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.titleCenterTextView;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null) {
                    return new IncludeTitlebarLeftImageCenterTextBinding((RelativeLayout) view, frameLayout, imageView, materialTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeTitlebarLeftImageCenterTextBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeTitlebarLeftImageCenterTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_titlebar_left_image_center_text, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
