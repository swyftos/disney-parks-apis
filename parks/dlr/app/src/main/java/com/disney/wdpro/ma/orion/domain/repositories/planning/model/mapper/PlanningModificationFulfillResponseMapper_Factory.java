package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class PlanningModificationFulfillResponseMapper_Factory implements e<PlanningModificationFulfillResponseMapper> {
    private final j<PlanningFulfillResponseMapper> mapperProvider;

    private PlanningModificationFulfillResponseMapper_Factory(j<PlanningFulfillResponseMapper> jVar) {
        this.mapperProvider = jVar;
    }

    public static PlanningModificationFulfillResponseMapper_Factory create(j<PlanningFulfillResponseMapper> jVar) {
        return new PlanningModificationFulfillResponseMapper_Factory(jVar);
    }

    public static PlanningModificationFulfillResponseMapper newInstance(PlanningFulfillResponseMapper planningFulfillResponseMapper) {
        return new PlanningModificationFulfillResponseMapper(planningFulfillResponseMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningModificationFulfillResponseMapper m85get() {
        return newInstance((PlanningFulfillResponseMapper) this.mapperProvider.get());
    }
}
