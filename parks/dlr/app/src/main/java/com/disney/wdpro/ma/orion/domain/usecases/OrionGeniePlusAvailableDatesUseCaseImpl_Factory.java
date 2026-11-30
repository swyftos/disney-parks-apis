package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusAvailableDatesUseCaseImpl_Factory implements e<OrionGeniePlusAvailableDatesUseCaseImpl> {
    private final j<OrionGeniePlusAvailabilityRepository> repositoryProvider;

    private OrionGeniePlusAvailableDatesUseCaseImpl_Factory(j<OrionGeniePlusAvailabilityRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusAvailableDatesUseCaseImpl_Factory create(j<OrionGeniePlusAvailabilityRepository> jVar) {
        return new OrionGeniePlusAvailableDatesUseCaseImpl_Factory(jVar);
    }

    public static OrionGeniePlusAvailableDatesUseCaseImpl newInstance(OrionGeniePlusAvailabilityRepository orionGeniePlusAvailabilityRepository) {
        return new OrionGeniePlusAvailableDatesUseCaseImpl(orionGeniePlusAvailabilityRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailableDatesUseCaseImpl m115get() {
        return newInstance((OrionGeniePlusAvailabilityRepository) this.repositoryProvider.get());
    }
}
