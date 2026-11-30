package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class PlanningOrderModelMapper_Factory implements e<PlanningOrderModelMapper> {
    private final j<PlanningOrderItemModelMapper> planningOrderItemModelMapperProvider;

    private PlanningOrderModelMapper_Factory(j<PlanningOrderItemModelMapper> jVar) {
        this.planningOrderItemModelMapperProvider = jVar;
    }

    public static PlanningOrderModelMapper_Factory create(j<PlanningOrderItemModelMapper> jVar) {
        return new PlanningOrderModelMapper_Factory(jVar);
    }

    public static PlanningOrderModelMapper newInstance(PlanningOrderItemModelMapper planningOrderItemModelMapper) {
        return new PlanningOrderModelMapper(planningOrderItemModelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningOrderModelMapper m87get() {
        return newInstance((PlanningOrderItemModelMapper) this.planningOrderItemModelMapperProvider.get());
    }
}
