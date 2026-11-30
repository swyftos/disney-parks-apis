package com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGeniePlusAvailabilityMapper_Factory implements e<OrionGeniePlusAvailabilityMapper> {
    private final j<OrionGeniePlusAvailabilityProductMapper> mapperProvider;

    private OrionGeniePlusAvailabilityMapper_Factory(j<OrionGeniePlusAvailabilityProductMapper> jVar) {
        this.mapperProvider = jVar;
    }

    public static OrionGeniePlusAvailabilityMapper_Factory create(j<OrionGeniePlusAvailabilityProductMapper> jVar) {
        return new OrionGeniePlusAvailabilityMapper_Factory(jVar);
    }

    public static OrionGeniePlusAvailabilityMapper newInstance(OrionGeniePlusAvailabilityProductMapper orionGeniePlusAvailabilityProductMapper) {
        return new OrionGeniePlusAvailabilityMapper(orionGeniePlusAvailabilityProductMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailabilityMapper m38get() {
        return newInstance((OrionGeniePlusAvailabilityProductMapper) this.mapperProvider.get());
    }
}
