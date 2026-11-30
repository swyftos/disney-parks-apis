package com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time;

import com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGetGuestsEligibilityAndTimesUseCaseImpl_Factory implements e<OrionGetGuestsEligibilityAndTimesUseCaseImpl> {
    private final j<OrionEligibilityRepository> guestsRepositoryProvider;
    private final j<OrionAvailabilityRepository> productAvailabilityRepositoryProvider;

    private OrionGetGuestsEligibilityAndTimesUseCaseImpl_Factory(j<OrionAvailabilityRepository> jVar, j<OrionEligibilityRepository> jVar2) {
        this.productAvailabilityRepositoryProvider = jVar;
        this.guestsRepositoryProvider = jVar2;
    }

    public static OrionGetGuestsEligibilityAndTimesUseCaseImpl_Factory create(j<OrionAvailabilityRepository> jVar, j<OrionEligibilityRepository> jVar2) {
        return new OrionGetGuestsEligibilityAndTimesUseCaseImpl_Factory(jVar, jVar2);
    }

    public static OrionGetGuestsEligibilityAndTimesUseCaseImpl newInstance(OrionAvailabilityRepository orionAvailabilityRepository, OrionEligibilityRepository orionEligibilityRepository) {
        return new OrionGetGuestsEligibilityAndTimesUseCaseImpl(orionAvailabilityRepository, orionEligibilityRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGetGuestsEligibilityAndTimesUseCaseImpl m109get() {
        return newInstance((OrionAvailabilityRepository) this.productAvailabilityRepositoryProvider.get(), (OrionEligibilityRepository) this.guestsRepositoryProvider.get());
    }
}
