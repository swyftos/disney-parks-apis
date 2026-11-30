package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class PlanningOrderProductModelMapper_Factory implements e<PlanningOrderProductModelMapper> {

    private static final class InstanceHolder {
        static final PlanningOrderProductModelMapper_Factory INSTANCE = new PlanningOrderProductModelMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static PlanningOrderProductModelMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PlanningOrderProductModelMapper newInstance() {
        return new PlanningOrderProductModelMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningOrderProductModelMapper m88get() {
        return newInstance();
    }
}
