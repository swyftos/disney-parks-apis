package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvidesNavigationProvider$orion_ui_releaseFactory(orionGeniePlusV2PurchaseActivityModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$orion_ui_release(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        return (ScreenNavigationHelper) i.e(orionGeniePlusV2PurchaseActivityModule.providesNavigationProvider$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m747get() {
        return providesNavigationProvider$orion_ui_release(this.module);
    }
}
