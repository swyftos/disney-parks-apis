package com.disney.wdpro.ma.orion.ui.hub.di;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionHubModule module;

    private OrionHubModule_ProvideOrionGenieOnboardingFactory(OrionHubModule orionHubModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionHubModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionHubModule_ProvideOrionGenieOnboardingFactory create(OrionHubModule orionHubModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionHubModule_ProvideOrionGenieOnboardingFactory(orionHubModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionHubModule orionHubModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionHubModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m436get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
