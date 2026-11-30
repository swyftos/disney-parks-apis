package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionV2NavigationMachineProviderFactory implements e<OrionGeniePlusV2PurchaseNavigationMachineProvider> {
    private final OrionGeniePlusV2PurchaseNavigationModule module;

    private OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionV2NavigationMachineProviderFactory(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule) {
        this.module = orionGeniePlusV2PurchaseNavigationModule;
    }

    public static OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionV2NavigationMachineProviderFactory create(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule) {
        return new OrionGeniePlusV2PurchaseNavigationModule_ProvidesOrionV2NavigationMachineProviderFactory(orionGeniePlusV2PurchaseNavigationModule);
    }

    public static OrionGeniePlusV2PurchaseNavigationMachineProvider providesOrionV2NavigationMachineProvider(OrionGeniePlusV2PurchaseNavigationModule orionGeniePlusV2PurchaseNavigationModule) {
        return (OrionGeniePlusV2PurchaseNavigationMachineProvider) i.e(orionGeniePlusV2PurchaseNavigationModule.providesOrionV2NavigationMachineProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2PurchaseNavigationMachineProvider m496get() {
        return providesOrionV2NavigationMachineProvider(this.module);
    }
}
