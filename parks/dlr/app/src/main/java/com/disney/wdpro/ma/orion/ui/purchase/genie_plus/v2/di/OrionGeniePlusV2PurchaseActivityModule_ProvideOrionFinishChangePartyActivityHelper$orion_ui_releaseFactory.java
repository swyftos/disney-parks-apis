package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionFinishChangePartyActivityHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory implements e<OrionFinishChangePartyActivityHelper> {
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvideOrionFinishChangePartyActivityHelper$orion_ui_releaseFactory(orionGeniePlusV2PurchaseActivityModule);
    }

    public static OrionFinishChangePartyActivityHelper provideOrionFinishChangePartyActivityHelper$orion_ui_release(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule) {
        return (OrionFinishChangePartyActivityHelper) i.e(orionGeniePlusV2PurchaseActivityModule.provideOrionFinishChangePartyActivityHelper$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFinishChangePartyActivityHelper m744get() {
        return provideOrionFinishChangePartyActivityHelper$orion_ui_release(this.module);
    }
}
