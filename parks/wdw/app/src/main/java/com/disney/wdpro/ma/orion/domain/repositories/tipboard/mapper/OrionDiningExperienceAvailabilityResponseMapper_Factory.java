package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionDiningExperienceAvailabilityResponseMapper_Factory implements e<OrionDiningExperienceAvailabilityResponseMapper> {
    private final j<m> facilityRepositoryProvider;
    private final j<OrionWaitTimeProvider> orionWaitTimeProvider;

    private OrionDiningExperienceAvailabilityResponseMapper_Factory(j<m> jVar, j<OrionWaitTimeProvider> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.orionWaitTimeProvider = jVar2;
    }

    public static OrionDiningExperienceAvailabilityResponseMapper_Factory create(j<m> jVar, j<OrionWaitTimeProvider> jVar2) {
        return new OrionDiningExperienceAvailabilityResponseMapper_Factory(jVar, jVar2);
    }

    public static OrionDiningExperienceAvailabilityResponseMapper newInstance(m mVar, OrionWaitTimeProvider orionWaitTimeProvider) {
        return new OrionDiningExperienceAvailabilityResponseMapper(mVar, orionWaitTimeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDiningExperienceAvailabilityResponseMapper m105get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (OrionWaitTimeProvider) this.orionWaitTimeProvider.get());
    }
}
