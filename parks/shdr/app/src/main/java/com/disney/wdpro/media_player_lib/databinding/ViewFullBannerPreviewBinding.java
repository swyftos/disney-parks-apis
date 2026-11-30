package com.disney.wdpro.media_player_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.disney.wdpro.media_player_lib.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewFullBannerPreviewBinding implements ViewBinding {
    private final ConstraintLayout rootView;

    private ViewFullBannerPreviewBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    public static ViewFullBannerPreviewBinding bind(View view) {
        if (view != null) {
            return new ViewFullBannerPreviewBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static ViewFullBannerPreviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewFullBannerPreviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_full_banner_preview, viewGroup, false);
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
