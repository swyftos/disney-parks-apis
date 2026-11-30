package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvideOrionGenieOnboardingFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvideOrionGenieOnboardingFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvideOrionGenieOnboardingFactory(orionGeniePlusV2PurchaseActivityModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionGeniePlusV2PurchaseActivityModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m745get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
