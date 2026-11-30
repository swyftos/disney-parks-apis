package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class PlanningFulfillResponseMapper_Factory implements e<PlanningFulfillResponseMapper> {

    private static final class InstanceHolder {
        static final PlanningFulfillResponseMapper_Factory INSTANCE = new PlanningFulfillResponseMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static PlanningFulfillResponseMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PlanningFulfillResponseMapper newInstance() {
        return new PlanningFulfillResponseMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningFulfillResponseMapper m83get() {
        return newInstance();
    }
}
