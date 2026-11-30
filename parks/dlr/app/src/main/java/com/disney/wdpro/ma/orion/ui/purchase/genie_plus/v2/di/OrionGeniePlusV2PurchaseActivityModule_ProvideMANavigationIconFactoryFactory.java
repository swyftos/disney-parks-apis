package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvideMANavigationIconFactoryFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvideMANavigationIconFactoryFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvideMANavigationIconFactoryFactory(orionGeniePlusV2PurchaseActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        return (MANavigationIconFactory) i.e(orionGeniePlusV2PurchaseActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m741get() {
        return provideMANavigationIconFactory(this.module);
    }
}
