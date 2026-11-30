package com.disney.wdpro.ma.orion.domain.repositories.order.mapper;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGeniePlusOrderDetailsMapper_Factory implements e<OrionGeniePlusOrderDetailsMapper> {
    private final j<OrionGeniePlusOrderItemDetailsMapper> orderItemsDetailsMapperProvider;

    private OrionGeniePlusOrderDetailsMapper_Factory(j<OrionGeniePlusOrderItemDetailsMapper> jVar) {
        this.orderItemsDetailsMapperProvider = jVar;
    }

    public static OrionGeniePlusOrderDetailsMapper_Factory create(j<OrionGeniePlusOrderItemDetailsMapper> jVar) {
        return new OrionGeniePlusOrderDetailsMapper_Factory(jVar);
    }

    public static OrionGeniePlusOrderDetailsMapper newInstance(OrionGeniePlusOrderItemDetailsMapper orionGeniePlusOrderItemDetailsMapper) {
        return new OrionGeniePlusOrderDetailsMapper(orionGeniePlusOrderItemDetailsMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusOrderDetailsMapper m66get() {
        return newInstance((OrionGeniePlusOrderItemDetailsMapper) this.orderItemsDetailsMapperProvider.get());
    }
}
