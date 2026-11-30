package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionGenieOnboardingFactory implements e<OrionGenieOnboarding> {
    private final j<OrionGenieOnboardingImpl> genieOnboardingImplProvider;
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionGenieOnboardingFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
        this.genieOnboardingImplProvider = jVar;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionGenieOnboardingFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<OrionGenieOnboardingImpl> jVar) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionGenieOnboardingFactory(orionFlexModsReviewAndConfirmActivityModule, jVar);
    }

    public static OrionGenieOnboarding provideOrionGenieOnboarding(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, OrionGenieOnboardingImpl orionGenieOnboardingImpl) {
        return (OrionGenieOnboarding) i.e(orionFlexModsReviewAndConfirmActivityModule.provideOrionGenieOnboarding(orionGenieOnboardingImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGenieOnboarding m357get() {
        return provideOrionGenieOnboarding(this.module, (OrionGenieOnboardingImpl) this.genieOnboardingImplProvider.get());
    }
}
