package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.carousel_image.banner.CustomAnimationView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewCarouselImageBannerBinding implements ViewBinding {
    public final CustomAnimationView customView;
    private final ConstraintLayout rootView;

    private ViewCarouselImageBannerBinding(ConstraintLayout constraintLayout, CustomAnimationView customAnimationView) {
        this.rootView = constraintLayout;
        this.customView = customAnimationView;
    }

    public static ViewCarouselImageBannerBinding bind(View view) {
        int i = R.id.custom_view;
        CustomAnimationView customAnimationView = (CustomAnimationView) ViewBindings.findChildViewById(view, i);
        if (customAnimationView != null) {
            return new ViewCarouselImageBannerBinding((ConstraintLayout) view, customAnimationView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewCarouselImageBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCarouselImageBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_carousel_image_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
