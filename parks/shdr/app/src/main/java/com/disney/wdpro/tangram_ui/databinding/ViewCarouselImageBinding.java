package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.carousel_image.banner.CarouselImageBanner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewCarouselImageBinding implements ViewBinding {
    public final CarouselImageBanner headerBanner;
    private final ConstraintLayout rootView;

    private ViewCarouselImageBinding(ConstraintLayout constraintLayout, CarouselImageBanner carouselImageBanner) {
        this.rootView = constraintLayout;
        this.headerBanner = carouselImageBanner;
    }

    public static ViewCarouselImageBinding bind(View view) {
        int i = R.id.header_banner;
        CarouselImageBanner carouselImageBanner = (CarouselImageBanner) ViewBindings.findChildViewById(view, i);
        if (carouselImageBanner != null) {
            return new ViewCarouselImageBinding((ConstraintLayout) view, carouselImageBanner);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewCarouselImageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCarouselImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_carousel_image, viewGroup, false);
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
