package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class PlanningCheckoutResponseMapper_Factory implements e<PlanningCheckoutResponseMapper> {

    private static final class InstanceHolder {
        static final PlanningCheckoutResponseMapper_Factory INSTANCE = new PlanningCheckoutResponseMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static PlanningCheckoutResponseMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PlanningCheckoutResponseMapper newInstance() {
        return new PlanningCheckoutResponseMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PlanningCheckoutResponseMapper m82get() {
        return newInstance();
    }
}
