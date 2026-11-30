package com.disney.wdpro.ma.orion.domain.usecases.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCaseImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGetUserEligibilityUseCaseModule_ProvideGetUserEligibilityUseCaseFactory implements e<OrionGetUserEligibilityUseCase> {
    private final j<OrionGetUserEligibilityUseCaseImpl> implProvider;
    private final OrionGetUserEligibilityUseCaseModule module;

    private OrionGetUserEligibilityUseCaseModule_ProvideGetUserEligibilityUseCaseFactory(OrionGetUserEligibilityUseCaseModule orionGetUserEligibilityUseCaseModule, j<OrionGetUserEligibilityUseCaseImpl> jVar) {
        this.module = orionGetUserEligibilityUseCaseModule;
        this.implProvider = jVar;
    }

    public static OrionGetUserEligibilityUseCaseModule_ProvideGetUserEligibilityUseCaseFactory create(OrionGetUserEligibilityUseCaseModule orionGetUserEligibilityUseCaseModule, j<OrionGetUserEligibilityUseCaseImpl> jVar) {
        return new OrionGetUserEligibilityUseCaseModule_ProvideGetUserEligibilityUseCaseFactory(orionGetUserEligibilityUseCaseModule, jVar);
    }

    public static OrionGetUserEligibilityUseCase provideGetUserEligibilityUseCase(OrionGetUserEligibilityUseCaseModule orionGetUserEligibilityUseCaseModule, OrionGetUserEligibilityUseCaseImpl orionGetUserEligibilityUseCaseImpl) {
        return (OrionGetUserEligibilityUseCase) i.e(orionGetUserEligibilityUseCaseModule.provideGetUserEligibilityUseCase(orionGetUserEligibilityUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetUserEligibilityUseCase m123get() {
        return provideGetUserEligibilityUseCase(this.module, (OrionGetUserEligibilityUseCaseImpl) this.implProvider.get());
    }
}
