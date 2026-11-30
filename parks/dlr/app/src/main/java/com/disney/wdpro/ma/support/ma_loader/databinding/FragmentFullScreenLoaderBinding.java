package com.disney.wdpro.ma.support.ma_loader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.ma_loader.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class FragmentFullScreenLoaderBinding implements a {
    public final MAAssetView maAssetView;
    public final TextView maLoaderText;
    private final LinearLayout rootView;

    private FragmentFullScreenLoaderBinding(LinearLayout linearLayout, MAAssetView mAAssetView, TextView textView) {
        this.rootView = linearLayout;
        this.maAssetView = mAAssetView;
        this.maLoaderText = textView;
    }

    public static FragmentFullScreenLoaderBinding bind(View view) {
        int i = R.id.ma_asset_view;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.ma_loader_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new FragmentFullScreenLoaderBinding((LinearLayout) view, mAAssetViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFullScreenLoaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFullScreenLoaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_full_screen_loader, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
