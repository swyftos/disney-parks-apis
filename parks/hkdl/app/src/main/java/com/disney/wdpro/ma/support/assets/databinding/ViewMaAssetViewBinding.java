package com.disney.wdpro.ma.support.assets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.disney.wdpro.ma.support.assets.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class ViewMaAssetViewBinding implements a {
    public final ImageView placeholderImageView;
    private final View rootView;

    private ViewMaAssetViewBinding(View view, ImageView imageView) {
        this.rootView = view;
        this.placeholderImageView = imageView;
    }

    public static ViewMaAssetViewBinding bind(View view) {
        int i = R.id.placeholderImageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            return new ViewMaAssetViewBinding(view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewMaAssetViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_ma_asset_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
