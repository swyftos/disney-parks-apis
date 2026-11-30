package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.mods;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper_Factory implements e<OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper> {
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<OrionWaitTimeProvider> orionWaitTimeProvider;

    private OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper_Factory(j<MAFacilityRepository> jVar, j<OrionWaitTimeProvider> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.orionWaitTimeProvider = jVar2;
    }

    public static OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper_Factory create(j<MAFacilityRepository> jVar, j<OrionWaitTimeProvider> jVar2) {
        return new OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper_Factory(jVar, jVar2);
    }

    public static OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper newInstance(MAFacilityRepository mAFacilityRepository, OrionWaitTimeProvider orionWaitTimeProvider) {
        return new OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper(mAFacilityRepository, orionWaitTimeProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsExperienceAvailabilityResponseToOrionModificationExperiencesMapper m9get() {
        return newInstance((MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionWaitTimeProvider) this.orionWaitTimeProvider.get());
    }
}
