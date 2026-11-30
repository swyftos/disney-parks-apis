package com.disney.wdpro.recommender.domain;

import com.disney.wdpro.recommender.core.manager.FacilityManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class OrionMapDataToMapDataResultMapper_Factory implements e<OrionMapDataToMapDataResultMapper> {
    private final j<FacilityManager> facilityManagerProvider;
    private final j<OrionMapPinsToMapPinsModelMapper> mapPinsMapperProvider;

    private OrionMapDataToMapDataResultMapper_Factory(j<OrionMapPinsToMapPinsModelMapper> jVar, j<FacilityManager> jVar2) {
        this.mapPinsMapperProvider = jVar;
        this.facilityManagerProvider = jVar2;
    }

    public static OrionMapDataToMapDataResultMapper_Factory create(j<OrionMapPinsToMapPinsModelMapper> jVar, j<FacilityManager> jVar2) {
        return new OrionMapDataToMapDataResultMapper_Factory(jVar, jVar2);
    }

    public static OrionMapDataToMapDataResultMapper newInstance(OrionMapPinsToMapPinsModelMapper orionMapPinsToMapPinsModelMapper, FacilityManager facilityManager) {
        return new OrionMapDataToMapDataResultMapper(orionMapPinsToMapPinsModelMapper, facilityManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionMapDataToMapDataResultMapper m258get() {
        return newInstance((OrionMapPinsToMapPinsModelMapper) this.mapPinsMapperProvider.get(), (FacilityManager) this.facilityManagerProvider.get());
    }
}
