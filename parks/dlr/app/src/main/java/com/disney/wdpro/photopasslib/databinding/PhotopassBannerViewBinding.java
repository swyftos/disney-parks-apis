package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotopassBannerViewBinding implements a {
    private final PhotoPassBannerView rootView;

    private PhotopassBannerViewBinding(PhotoPassBannerView photoPassBannerView) {
        this.rootView = photoPassBannerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PhotopassBannerViewBinding bind(View view) {
        if (view != 0) {
            return new PhotopassBannerViewBinding((PhotoPassBannerView) view);
        }
        throw new NullPointerException("rootView");
    }

    public static PhotopassBannerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PhotopassBannerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.photopass_banner_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public PhotoPassBannerView getRoot() {
        return this.rootView;
    }
}
