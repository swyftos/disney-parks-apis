package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class PlanningModificationCheckoutResponseMapper_Factory implements e<PlanningModificationCheckoutResponseMapper> {
    private final j<PlanningCheckoutResponseMapper> mapperProvider;

    private PlanningModificationCheckoutResponseMapper_Factory(j<PlanningCheckoutResponseMapper> jVar) {
        this.mapperProvider = jVar;
    }

    public static PlanningModificationCheckoutResponseMapper_Factory create(j<PlanningCheckoutResponseMapper> jVar) {
        return new PlanningModificationCheckoutResponseMapper_Factory(jVar);
    }

    public static PlanningModificationCheckoutResponseMapper newInstance(PlanningCheckoutResponseMapper planningCheckoutResponseMapper) {
        return new PlanningModificationCheckoutResponseMapper(planningCheckoutResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningModificationCheckoutResponseMapper m84get() {
        return newInstance((PlanningCheckoutResponseMapper) this.mapperProvider.get());
    }
}
