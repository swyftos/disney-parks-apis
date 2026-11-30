package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.genieplus.OrionGeniePlusAvailabilityRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusAvailabilityUseCaseImpl_Factory implements e<OrionGeniePlusAvailabilityUseCaseImpl> {
    private final j<OrionGeniePlusAvailabilityRepository> repositoryProvider;

    private OrionGeniePlusAvailabilityUseCaseImpl_Factory(j<OrionGeniePlusAvailabilityRepository> jVar) {
        this.repositoryProvider = jVar;
    }

    public static OrionGeniePlusAvailabilityUseCaseImpl_Factory create(j<OrionGeniePlusAvailabilityRepository> jVar) {
        return new OrionGeniePlusAvailabilityUseCaseImpl_Factory(jVar);
    }

    public static OrionGeniePlusAvailabilityUseCaseImpl newInstance(OrionGeniePlusAvailabilityRepository orionGeniePlusAvailabilityRepository) {
        return new OrionGeniePlusAvailabilityUseCaseImpl(orionGeniePlusAvailabilityRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailabilityUseCaseImpl m114get() {
        return newInstance((OrionGeniePlusAvailabilityRepository) this.repositoryProvider.get());
    }
}
