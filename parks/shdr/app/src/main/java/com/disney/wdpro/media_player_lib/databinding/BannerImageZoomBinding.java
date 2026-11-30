package com.disney.wdpro.media_player_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.render.ZoomImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BannerImageZoomBinding implements ViewBinding {
    public final ZoomImageView mBigImage;
    private final ZoomImageView rootView;

    private BannerImageZoomBinding(ZoomImageView zoomImageView, ZoomImageView zoomImageView2) {
        this.rootView = zoomImageView;
        this.mBigImage = zoomImageView2;
    }

    public static BannerImageZoomBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ZoomImageView zoomImageView = (ZoomImageView) view;
        return new BannerImageZoomBinding(zoomImageView, zoomImageView);
    }

    public static BannerImageZoomBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BannerImageZoomBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.banner_image_zoom, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ZoomImageView getRoot() {
        return this.rootView;
    }
}
