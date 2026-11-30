package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementOptionItemViewBinding implements a {
    public final MAIconWithTextCompoundView iconWithTextView;
    private final MAIconWithTextCompoundView rootView;

    private PamPurchasedEntitlementOptionItemViewBinding(MAIconWithTextCompoundView mAIconWithTextCompoundView, MAIconWithTextCompoundView mAIconWithTextCompoundView2) {
        this.rootView = mAIconWithTextCompoundView;
        this.iconWithTextView = mAIconWithTextCompoundView2;
    }

    public static PamPurchasedEntitlementOptionItemViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundView = (MAIconWithTextCompoundView) view;
        return new PamPurchasedEntitlementOptionItemViewBinding(mAIconWithTextCompoundView, mAIconWithTextCompoundView);
    }

    public static PamPurchasedEntitlementOptionItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PamPurchasedEntitlementOptionItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pam_purchased_entitlement_option_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MAIconWithTextCompoundView getRoot() {
        return this.rootView;
    }
}
