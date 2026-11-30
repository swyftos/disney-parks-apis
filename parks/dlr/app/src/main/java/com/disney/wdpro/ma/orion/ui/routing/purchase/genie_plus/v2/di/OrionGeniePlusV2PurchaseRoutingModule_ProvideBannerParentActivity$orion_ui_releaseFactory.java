package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionGeniePlusV2PurchaseRoutingModule module;

    private OrionGeniePlusV2PurchaseRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        this.module = orionGeniePlusV2PurchaseRoutingModule;
    }

    public static OrionGeniePlusV2PurchaseRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        return new OrionGeniePlusV2PurchaseRoutingModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionGeniePlusV2PurchaseRoutingModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        return (r) i.e(orionGeniePlusV2PurchaseRoutingModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m921get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
