package com.disney.wdpro.ma.orion.domain.repositories.genieplus.mapper;

import jm0.e;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGeniePlusAvailabilityProductMapper_Factory implements e<OrionGeniePlusAvailabilityProductMapper> {

    private static final class InstanceHolder {
        static final OrionGeniePlusAvailabilityProductMapper_Factory INSTANCE = new OrionGeniePlusAvailabilityProductMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionGeniePlusAvailabilityProductMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionGeniePlusAvailabilityProductMapper newInstance() {
        return new OrionGeniePlusAvailabilityProductMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusAvailabilityProductMapper m39get() {
        return newInstance();
    }
}
