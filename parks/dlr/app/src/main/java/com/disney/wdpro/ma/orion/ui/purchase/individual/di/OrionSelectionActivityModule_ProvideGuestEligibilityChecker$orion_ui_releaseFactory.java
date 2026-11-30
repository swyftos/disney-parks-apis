package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory implements e<OrionGuestEligibilityChecker> {
    private final j<OrionGetUserEligibilityUseCase> getUserEligibilityUseCaseProvider;
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(OrionSelectionActivityModule orionSelectionActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        this.module = orionSelectionActivityModule;
        this.getUserEligibilityUseCaseProvider = jVar;
    }

    public static OrionSelectionActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory create(OrionSelectionActivityModule orionSelectionActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        return new OrionSelectionActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(orionSelectionActivityModule, jVar);
    }

    public static OrionGuestEligibilityChecker provideGuestEligibilityChecker$orion_ui_release(OrionSelectionActivityModule orionSelectionActivityModule, OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase) {
        return (OrionGuestEligibilityChecker) i.e(orionSelectionActivityModule.provideGuestEligibilityChecker$orion_ui_release(orionGetUserEligibilityUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestEligibilityChecker m771get() {
        return provideGuestEligibilityChecker$orion_ui_release(this.module, (OrionGetUserEligibilityUseCase) this.getUserEligibilityUseCaseProvider.get());
    }
}
