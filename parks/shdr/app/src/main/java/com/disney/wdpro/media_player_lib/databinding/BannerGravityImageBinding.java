package com.disney.wdpro.media_player_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.support.views.gravity_rotation.imp.GravityRotationImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BannerGravityImageBinding implements ViewBinding {
    public final GravityRotationImageView backImageview;
    private final ConstraintLayout rootView;

    private BannerGravityImageBinding(ConstraintLayout constraintLayout, GravityRotationImageView gravityRotationImageView) {
        this.rootView = constraintLayout;
        this.backImageview = gravityRotationImageView;
    }

    public static BannerGravityImageBinding bind(View view) {
        int i = R$id.back_imageview;
        GravityRotationImageView gravityRotationImageView = (GravityRotationImageView) ViewBindings.findChildViewById(view, i);
        if (gravityRotationImageView != null) {
            return new BannerGravityImageBinding((ConstraintLayout) view, gravityRotationImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static BannerGravityImageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static BannerGravityImageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.banner_gravity_image, viewGroup, false);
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
