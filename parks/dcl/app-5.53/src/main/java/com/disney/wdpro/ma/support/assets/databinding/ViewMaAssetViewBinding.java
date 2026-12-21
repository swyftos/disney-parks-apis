package com.disney.wdpro.ma.support.assets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.R$id;
import com.disney.wdpro.ma.support.assets.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class ViewMaAssetViewBinding implements ViewBinding {
    public final ImageView placeholderImageView;
    private final View rootView;

    private ViewMaAssetViewBinding(View view, ImageView imageView) {
        this.rootView = view;
        this.placeholderImageView = imageView;
    }

    public static ViewMaAssetViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.view_ma_asset_view, viewGroup);
        return bind(viewGroup);
    }

    public static ViewMaAssetViewBinding bind(View view) {
        int i = R$id.placeholderImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            return new ViewMaAssetViewBinding(view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
