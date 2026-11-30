package com.disney.wdpro.ma.orion.ui.party.change.di.activity;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChangePartyActivityModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionChangePartyActivityModule module;

    private OrionChangePartyActivityModule_ProvideOrionGenieOnboardingFactory(OrionChangePartyActivityModule orionChangePartyActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionChangePartyActivityModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionChangePartyActivityModule_ProvideOrionGenieOnboardingFactory create(OrionChangePartyActivityModule orionChangePartyActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionChangePartyActivityModule_ProvideOrionGenieOnboardingFactory(orionChangePartyActivityModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionChangePartyActivityModule orionChangePartyActivityModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionChangePartyActivityModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m623get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
