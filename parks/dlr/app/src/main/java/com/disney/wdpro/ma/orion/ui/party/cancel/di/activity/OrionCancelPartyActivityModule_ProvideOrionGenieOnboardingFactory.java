package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCancelPartyActivityModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionCancelPartyActivityModule module;

    private OrionCancelPartyActivityModule_ProvideOrionGenieOnboardingFactory(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionCancelPartyActivityModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionCancelPartyActivityModule_ProvideOrionGenieOnboardingFactory create(OrionCancelPartyActivityModule orionCancelPartyActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionCancelPartyActivityModule_ProvideOrionGenieOnboardingFactory(orionCancelPartyActivityModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionCancelPartyActivityModule orionCancelPartyActivityModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionCancelPartyActivityModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m608get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
