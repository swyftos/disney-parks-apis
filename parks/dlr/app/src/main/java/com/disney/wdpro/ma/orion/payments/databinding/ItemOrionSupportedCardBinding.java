package com.disney.wdpro.ma.orion.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class ItemOrionSupportedCardBinding implements a {
    private final MAAssetView rootView;
    public final MAAssetView supportedCardAsset;

    private ItemOrionSupportedCardBinding(MAAssetView mAAssetView, MAAssetView mAAssetView2) {
        this.rootView = mAAssetView;
        this.supportedCardAsset = mAAssetView2;
    }

    public static ItemOrionSupportedCardBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MAAssetView mAAssetView = (MAAssetView) view;
        return new ItemOrionSupportedCardBinding(mAAssetView, mAAssetView);
    }

    public static ItemOrionSupportedCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemOrionSupportedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_orion_supported_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MAAssetView getRoot() {
        return this.rootView;
    }
}
