package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardSmartBannerView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipboardSmartBannerContainerBinding implements a {
    public final OrionTipBoardSmartBannerView purchaseBannerView;
    private final OrionTipBoardSmartBannerView rootView;

    private OrionTipboardSmartBannerContainerBinding(OrionTipBoardSmartBannerView orionTipBoardSmartBannerView, OrionTipBoardSmartBannerView orionTipBoardSmartBannerView2) {
        this.rootView = orionTipBoardSmartBannerView;
        this.purchaseBannerView = orionTipBoardSmartBannerView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionTipboardSmartBannerContainerBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionTipBoardSmartBannerView orionTipBoardSmartBannerView = (OrionTipBoardSmartBannerView) view;
        return new OrionTipboardSmartBannerContainerBinding(orionTipBoardSmartBannerView, orionTipBoardSmartBannerView);
    }

    public static OrionTipboardSmartBannerContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardSmartBannerContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_smart_banner_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionTipBoardSmartBannerView getRoot() {
        return this.rootView;
    }
}
