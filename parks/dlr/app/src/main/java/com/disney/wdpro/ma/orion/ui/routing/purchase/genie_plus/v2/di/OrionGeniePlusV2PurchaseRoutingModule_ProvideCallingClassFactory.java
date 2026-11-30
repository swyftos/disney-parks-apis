package com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseRoutingModule_ProvideCallingClassFactory implements e<String> {
    private final OrionGeniePlusV2PurchaseRoutingModule module;

    private OrionGeniePlusV2PurchaseRoutingModule_ProvideCallingClassFactory(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        this.module = orionGeniePlusV2PurchaseRoutingModule;
    }

    public static OrionGeniePlusV2PurchaseRoutingModule_ProvideCallingClassFactory create(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        return new OrionGeniePlusV2PurchaseRoutingModule_ProvideCallingClassFactory(orionGeniePlusV2PurchaseRoutingModule);
    }

    public static String provideCallingClass(OrionGeniePlusV2PurchaseRoutingModule orionGeniePlusV2PurchaseRoutingModule) {
        return (String) i.e(orionGeniePlusV2PurchaseRoutingModule.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
