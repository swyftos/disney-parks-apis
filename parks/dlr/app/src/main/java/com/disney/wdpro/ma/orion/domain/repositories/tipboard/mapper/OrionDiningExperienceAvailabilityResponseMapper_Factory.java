package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionDiningExperienceAvailabilityResponseMapper_Factory implements e<OrionDiningExperienceAvailabilityResponseMapper> {
    private final j<l> facilityRepositoryProvider;
    private final j<OrionWaitTimeProvider> orionWaitTimeProvider;

    private OrionDiningExperienceAvailabilityResponseMapper_Factory(j<l> jVar, j<OrionWaitTimeProvider> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.orionWaitTimeProvider = jVar2;
    }

    public static OrionDiningExperienceAvailabilityResponseMapper_Factory create(j<l> jVar, j<OrionWaitTimeProvider> jVar2) {
        return new OrionDiningExperienceAvailabilityResponseMapper_Factory(jVar, jVar2);
    }

    public static OrionDiningExperienceAvailabilityResponseMapper newInstance(l lVar, OrionWaitTimeProvider orionWaitTimeProvider) {
        return new OrionDiningExperienceAvailabilityResponseMapper(lVar, orionWaitTimeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDiningExperienceAvailabilityResponseMapper m105get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (OrionWaitTimeProvider) this.orionWaitTimeProvider.get());
    }
}
