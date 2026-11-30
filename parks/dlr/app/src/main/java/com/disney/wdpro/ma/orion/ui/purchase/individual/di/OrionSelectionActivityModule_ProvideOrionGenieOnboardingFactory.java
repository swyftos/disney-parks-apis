package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideOrionGenieOnboardingFactory(OrionSelectionActivityModule orionSelectionActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionSelectionActivityModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionSelectionActivityModule_ProvideOrionGenieOnboardingFactory create(OrionSelectionActivityModule orionSelectionActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionSelectionActivityModule_ProvideOrionGenieOnboardingFactory(orionSelectionActivityModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionSelectionActivityModule orionSelectionActivityModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionSelectionActivityModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m778get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
