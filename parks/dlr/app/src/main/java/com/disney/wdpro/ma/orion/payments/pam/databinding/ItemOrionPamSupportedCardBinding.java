package com.disney.wdpro.ma.orion.payments.pam.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.payments.pam.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class ItemOrionPamSupportedCardBinding implements a {
    private final MAAssetView rootView;
    public final MAAssetView supportedCardAsset;

    private ItemOrionPamSupportedCardBinding(MAAssetView mAAssetView, MAAssetView mAAssetView2) {
        this.rootView = mAAssetView;
        this.supportedCardAsset = mAAssetView2;
    }

    public static ItemOrionPamSupportedCardBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MAAssetView mAAssetView = (MAAssetView) view;
        return new ItemOrionPamSupportedCardBinding(mAAssetView, mAAssetView);
    }

    public static ItemOrionPamSupportedCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemOrionPamSupportedCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_orion_pam_supported_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MAAssetView getRoot() {
        return this.rootView;
    }
}
