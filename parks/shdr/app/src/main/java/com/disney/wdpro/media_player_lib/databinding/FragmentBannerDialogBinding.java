package com.disney.wdpro.media_player_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentBannerDialogBinding implements ViewBinding {
    public final AppCompatImageView btnClose;
    public final SimpleBanner dialogBanner;
    private final FrameLayout rootView;

    private FragmentBannerDialogBinding(FrameLayout frameLayout, AppCompatImageView appCompatImageView, SimpleBanner simpleBanner) {
        this.rootView = frameLayout;
        this.btnClose = appCompatImageView;
        this.dialogBanner = simpleBanner;
    }

    public static FragmentBannerDialogBinding bind(View view) {
        int i = R$id.btn_close;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
        if (appCompatImageView != null) {
            i = R$id.dialog_banner;
            SimpleBanner simpleBanner = (SimpleBanner) ViewBindings.findChildViewById(view, i);
            if (simpleBanner != null) {
                return new FragmentBannerDialogBinding((FrameLayout) view, appCompatImageView, simpleBanner);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentBannerDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentBannerDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.fragment_banner_dialog, viewGroup, false);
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
