package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexBookingActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory implements e<OrionGuestEligibilityChecker> {
    private final j<OrionGetUserEligibilityUseCase> getUserEligibilityUseCaseProvider;
    private final OrionFlexBookingActivityModule module;

    private OrionFlexBookingActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        this.module = orionFlexBookingActivityModule;
        this.getUserEligibilityUseCaseProvider = jVar;
    }

    public static OrionFlexBookingActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory create(OrionFlexBookingActivityModule orionFlexBookingActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        return new OrionFlexBookingActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(orionFlexBookingActivityModule, jVar);
    }

    public static OrionGuestEligibilityChecker provideGuestEligibilityChecker$orion_ui_release(OrionFlexBookingActivityModule orionFlexBookingActivityModule, OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase) {
        return (OrionGuestEligibilityChecker) i.e(orionFlexBookingActivityModule.provideGuestEligibilityChecker$orion_ui_release(orionGetUserEligibilityUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestEligibilityChecker m34get() {
        return provideGuestEligibilityChecker$orion_ui_release(this.module, (OrionGetUserEligibilityUseCase) this.getUserEligibilityUseCaseProvider.get());
    }
}
