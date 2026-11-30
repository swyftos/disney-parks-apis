package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsActivityModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionFlexModsActivityModule module;

    private OrionFlexModsActivityModule_ProvideOrionGenieOnboardingFactory(OrionFlexModsActivityModule orionFlexModsActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionFlexModsActivityModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionFlexModsActivityModule_ProvideOrionGenieOnboardingFactory create(OrionFlexModsActivityModule orionFlexModsActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionFlexModsActivityModule_ProvideOrionGenieOnboardingFactory(orionFlexModsActivityModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionFlexModsActivityModule orionFlexModsActivityModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionFlexModsActivityModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m307get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
