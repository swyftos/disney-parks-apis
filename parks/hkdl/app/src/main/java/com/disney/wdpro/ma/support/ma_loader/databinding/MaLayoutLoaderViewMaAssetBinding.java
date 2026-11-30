package com.disney.wdpro.ma.support.ma_loader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.ma_loader.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaLayoutLoaderViewMaAssetBinding implements a {
    public final TextView elapsedLoaderDescription;
    public final ConstraintLayout loaderContainer;
    public final TextView loaderDescription;
    public final Flow loaderFlow;
    public final TextSwitcher loaderTextSwitcher;
    public final MAAssetView loaderView;
    private final ConstraintLayout rootView;

    private MaLayoutLoaderViewMaAssetBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, Flow flow, TextSwitcher textSwitcher, MAAssetView mAAssetView) {
        this.rootView = constraintLayout;
        this.elapsedLoaderDescription = textView;
        this.loaderContainer = constraintLayout2;
        this.loaderDescription = textView2;
        this.loaderFlow = flow;
        this.loaderTextSwitcher = textSwitcher;
        this.loaderView = mAAssetView;
    }

    public static MaLayoutLoaderViewMaAssetBinding bind(View view) {
        Flow flowA;
        MAAssetView mAAssetViewA;
        int i = R.id.elapsedLoaderDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.loaderDescription;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (flowA = b.a(view, (i = R.id.loaderFlow))) != null) {
                i = R.id.loaderTextSwitcher;
                TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i);
                if (textSwitcher != null && (mAAssetViewA = b.a(view, (i = R.id.loaderView))) != null) {
                    return new MaLayoutLoaderViewMaAssetBinding(constraintLayout, textView, constraintLayout, textView2, flowA, textSwitcher, mAAssetViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaLayoutLoaderViewMaAssetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaLayoutLoaderViewMaAssetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_layout_loader_view_ma_asset, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
