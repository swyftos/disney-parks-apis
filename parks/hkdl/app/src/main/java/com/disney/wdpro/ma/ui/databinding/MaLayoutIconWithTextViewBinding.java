package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaLayoutIconWithTextViewBinding implements a {
    public final MAAssetView iconAssetView;
    private final View rootView;
    public final TextView textTv;

    private MaLayoutIconWithTextViewBinding(View view, MAAssetView mAAssetView, TextView textView) {
        this.rootView = view;
        this.iconAssetView = mAAssetView;
        this.textTv = textView;
    }

    public static MaLayoutIconWithTextViewBinding bind(View view) {
        int i = R.id.iconAssetView;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.textTv;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new MaLayoutIconWithTextViewBinding(view, mAAssetViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaLayoutIconWithTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ma_layout_icon_with_text_view, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
