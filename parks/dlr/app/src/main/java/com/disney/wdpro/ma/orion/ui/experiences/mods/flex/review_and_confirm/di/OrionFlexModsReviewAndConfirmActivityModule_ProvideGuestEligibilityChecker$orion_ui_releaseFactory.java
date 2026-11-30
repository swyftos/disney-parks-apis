package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory implements e<OrionGuestEligibilityChecker> {
    private final j<OrionGetUserEligibilityUseCase> getUserEligibilityUseCaseProvider;
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
        this.getUserEligibilityUseCaseProvider = jVar;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(orionFlexModsReviewAndConfirmActivityModule, jVar);
    }

    public static OrionGuestEligibilityChecker provideGuestEligibilityChecker$orion_ui_release(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase) {
        return (OrionGuestEligibilityChecker) i.e(orionFlexModsReviewAndConfirmActivityModule.provideGuestEligibilityChecker$orion_ui_release(orionGetUserEligibilityUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestEligibilityChecker m351get() {
        return provideGuestEligibilityChecker$orion_ui_release(this.module, (OrionGetUserEligibilityUseCase) this.getUserEligibilityUseCaseProvider.get());
    }
}
