package com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.di;

import com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCase;
import com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCaseImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionSelectTimeDomainModule_ProvideGuestEligibilityAndTimesUseCaseFactory implements e<OrionGetGuestsEligibilityAndTimesUseCase> {
    private final j<OrionGetGuestsEligibilityAndTimesUseCaseImpl> implProvider;
    private final OrionSelectTimeDomainModule module;

    private OrionSelectTimeDomainModule_ProvideGuestEligibilityAndTimesUseCaseFactory(OrionSelectTimeDomainModule orionSelectTimeDomainModule, j<OrionGetGuestsEligibilityAndTimesUseCaseImpl> jVar) {
        this.module = orionSelectTimeDomainModule;
        this.implProvider = jVar;
    }

    public static OrionSelectTimeDomainModule_ProvideGuestEligibilityAndTimesUseCaseFactory create(OrionSelectTimeDomainModule orionSelectTimeDomainModule, j<OrionGetGuestsEligibilityAndTimesUseCaseImpl> jVar) {
        return new OrionSelectTimeDomainModule_ProvideGuestEligibilityAndTimesUseCaseFactory(orionSelectTimeDomainModule, jVar);
    }

    public static OrionGetGuestsEligibilityAndTimesUseCase provideGuestEligibilityAndTimesUseCase(OrionSelectTimeDomainModule orionSelectTimeDomainModule, OrionGetGuestsEligibilityAndTimesUseCaseImpl orionGetGuestsEligibilityAndTimesUseCaseImpl) {
        return (OrionGetGuestsEligibilityAndTimesUseCase) i.e(orionSelectTimeDomainModule.provideGuestEligibilityAndTimesUseCase(orionGetGuestsEligibilityAndTimesUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetGuestsEligibilityAndTimesUseCase m110get() {
        return provideGuestEligibilityAndTimesUseCase(this.module, (OrionGetGuestsEligibilityAndTimesUseCaseImpl) this.implProvider.get());
    }
}
