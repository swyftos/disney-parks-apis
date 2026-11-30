package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipboardSmartBannerStaticViewBinding implements a {
    public final MAAssetView ivGeniePlus;
    public final MAAssetView ivNext;
    public final View parkBannerDividerBottom;
    public final View parkBannerDividerTop;
    private final ConstraintLayout rootView;
    public final TextView tvPurchaseBanner;

    private OrionTipboardSmartBannerStaticViewBinding(ConstraintLayout constraintLayout, MAAssetView mAAssetView, MAAssetView mAAssetView2, View view, View view2, TextView textView) {
        this.rootView = constraintLayout;
        this.ivGeniePlus = mAAssetView;
        this.ivNext = mAAssetView2;
        this.parkBannerDividerBottom = view;
        this.parkBannerDividerTop = view2;
        this.tvPurchaseBanner = textView;
    }

    public static OrionTipboardSmartBannerStaticViewBinding bind(View view) {
        MAAssetView mAAssetViewA;
        View viewA;
        View viewA2;
        int i = R.id.ivGeniePlus;
        MAAssetView mAAssetViewA2 = b.a(view, i);
        if (mAAssetViewA2 != null && (mAAssetViewA = b.a(view, (i = R.id.ivNext))) != null && (viewA = b.a(view, (i = R.id.parkBannerDividerBottom))) != null && (viewA2 = b.a(view, (i = R.id.parkBannerDividerTop))) != null) {
            i = R.id.tvPurchaseBanner;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OrionTipboardSmartBannerStaticViewBinding((ConstraintLayout) view, mAAssetViewA2, mAAssetViewA, viewA, viewA2, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionTipboardSmartBannerStaticViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardSmartBannerStaticViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_smart_banner_static_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
