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
public final class OrionTipboardSmartBannerUnavailableViewBinding implements a {
    public final MAAssetView ivGeniePlus;
    public final View parkBannerDividerBottom;
    public final View parkBannerDividerTop;
    private final ConstraintLayout rootView;
    public final TextView tvPurchaseBanner;

    private OrionTipboardSmartBannerUnavailableViewBinding(ConstraintLayout constraintLayout, MAAssetView mAAssetView, View view, View view2, TextView textView) {
        this.rootView = constraintLayout;
        this.ivGeniePlus = mAAssetView;
        this.parkBannerDividerBottom = view;
        this.parkBannerDividerTop = view2;
        this.tvPurchaseBanner = textView;
    }

    public static OrionTipboardSmartBannerUnavailableViewBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.ivGeniePlus;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null && (viewA = b.a(view, (i = R.id.parkBannerDividerBottom))) != null && (viewA2 = b.a(view, (i = R.id.parkBannerDividerTop))) != null) {
            i = R.id.tvPurchaseBanner;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OrionTipboardSmartBannerUnavailableViewBinding((ConstraintLayout) view, mAAssetViewA, viewA, viewA2, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionTipboardSmartBannerUnavailableViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardSmartBannerUnavailableViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_smart_banner_unavailable_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
