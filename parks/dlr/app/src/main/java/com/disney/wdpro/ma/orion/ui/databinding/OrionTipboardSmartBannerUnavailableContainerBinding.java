package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardUnavailableBannerView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipboardSmartBannerUnavailableContainerBinding implements a {
    public final OrionTipBoardUnavailableBannerView purchaseBannerView;
    private final OrionTipBoardUnavailableBannerView rootView;

    private OrionTipboardSmartBannerUnavailableContainerBinding(OrionTipBoardUnavailableBannerView orionTipBoardUnavailableBannerView, OrionTipBoardUnavailableBannerView orionTipBoardUnavailableBannerView2) {
        this.rootView = orionTipBoardUnavailableBannerView;
        this.purchaseBannerView = orionTipBoardUnavailableBannerView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OrionTipboardSmartBannerUnavailableContainerBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        OrionTipBoardUnavailableBannerView orionTipBoardUnavailableBannerView = (OrionTipBoardUnavailableBannerView) view;
        return new OrionTipboardSmartBannerUnavailableContainerBinding(orionTipBoardUnavailableBannerView, orionTipBoardUnavailableBannerView);
    }

    public static OrionTipboardSmartBannerUnavailableContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardSmartBannerUnavailableContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_smart_banner_unavailable_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public OrionTipBoardUnavailableBannerView getRoot() {
        return this.rootView;
    }
}
