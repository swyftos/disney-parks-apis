package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionEligibilityGuestsCacheHelper;
import com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionParkToUiModelMapper_Factory implements jm0.e<OrionParkToUiModelMapper> {
    private final jm0.j<OrionEligibilityGuestsCacheHelper> eligibilityGuestsCacheHelperProvider;
    private final jm0.j<MAFacilityRepositoryImpl> maFacilityRepositoryProvider;

    private OrionParkToUiModelMapper_Factory(jm0.j<MAFacilityRepositoryImpl> jVar, jm0.j<OrionEligibilityGuestsCacheHelper> jVar2) {
        this.maFacilityRepositoryProvider = jVar;
        this.eligibilityGuestsCacheHelperProvider = jVar2;
    }

    public static OrionParkToUiModelMapper_Factory create(jm0.j<MAFacilityRepositoryImpl> jVar, jm0.j<OrionEligibilityGuestsCacheHelper> jVar2) {
        return new OrionParkToUiModelMapper_Factory(jVar, jVar2);
    }

    public static OrionParkToUiModelMapper newInstance(MAFacilityRepositoryImpl mAFacilityRepositoryImpl, OrionEligibilityGuestsCacheHelper orionEligibilityGuestsCacheHelper) {
        return new OrionParkToUiModelMapper(mAFacilityRepositoryImpl, orionEligibilityGuestsCacheHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionParkToUiModelMapper m232get() {
        return newInstance((MAFacilityRepositoryImpl) this.maFacilityRepositoryProvider.get(), (OrionEligibilityGuestsCacheHelper) this.eligibilityGuestsCacheHelperProvider.get());
    }
}
