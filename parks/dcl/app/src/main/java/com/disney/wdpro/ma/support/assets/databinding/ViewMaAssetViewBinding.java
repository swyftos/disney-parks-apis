package com.disney.wdpro.ma.support.assets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.R$id;
import com.disney.wdpro.ma.support.assets.R$layout;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewMaAssetViewBinding implements ViewBinding {
    public final ImageView placeholderImageView;
    private final View rootView;

    private ViewMaAssetViewBinding(View view, ImageView imageView) {
        this.rootView = view;
        this.placeholderImageView = imageView;
    }

    public static ViewMaAssetViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(Message.Thread.PARENT_ATTRIBUTE_NAME);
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
