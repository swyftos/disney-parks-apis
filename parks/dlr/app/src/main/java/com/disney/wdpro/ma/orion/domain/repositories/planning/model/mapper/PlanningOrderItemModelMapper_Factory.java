package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class PlanningOrderItemModelMapper_Factory implements e<PlanningOrderItemModelMapper> {
    private final j<PlanningOrderProductModelMapper> planningOrderProductModelMapperProvider;

    private PlanningOrderItemModelMapper_Factory(j<PlanningOrderProductModelMapper> jVar) {
        this.planningOrderProductModelMapperProvider = jVar;
    }

    public static PlanningOrderItemModelMapper_Factory create(j<PlanningOrderProductModelMapper> jVar) {
        return new PlanningOrderItemModelMapper_Factory(jVar);
    }

    public static PlanningOrderItemModelMapper newInstance(PlanningOrderProductModelMapper planningOrderProductModelMapper) {
        return new PlanningOrderItemModelMapper(planningOrderProductModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningOrderItemModelMapper m86get() {
        return newInstance((PlanningOrderProductModelMapper) this.planningOrderProductModelMapperProvider.get());
    }
}
