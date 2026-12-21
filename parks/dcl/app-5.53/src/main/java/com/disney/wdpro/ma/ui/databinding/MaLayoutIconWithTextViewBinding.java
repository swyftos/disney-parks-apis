package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.ui.R$id;
import com.disney.wdpro.ma.ui.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaLayoutIconWithTextViewBinding implements ViewBinding {
    public final MAAssetView iconAssetView;
    private final View rootView;
    public final TextView textTv;

    private MaLayoutIconWithTextViewBinding(View view, MAAssetView mAAssetView, TextView textView) {
        this.rootView = view;
        this.iconAssetView = mAAssetView;
        this.textTv = textView;
    }

    public static MaLayoutIconWithTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R$layout.ma_layout_icon_with_text_view, viewGroup);
        return bind(viewGroup);
    }

    public static MaLayoutIconWithTextViewBinding bind(View view) {
        int i = R$id.iconAssetView;
        MAAssetView mAAssetView = (MAAssetView) ViewBindings.findChildViewById(view, i);
        if (mAAssetView != null) {
            i = R$id.textTv;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new MaLayoutIconWithTextViewBinding(view, mAAssetView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
