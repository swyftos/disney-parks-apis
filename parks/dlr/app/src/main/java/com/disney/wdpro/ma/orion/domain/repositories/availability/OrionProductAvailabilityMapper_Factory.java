package com.disney.wdpro.ma.orion.domain.repositories.availability;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionProductAvailabilityMapper_Factory implements e<OrionProductAvailabilityMapper> {

    private static final class InstanceHolder {
        static final OrionProductAvailabilityMapper_Factory INSTANCE = new OrionProductAvailabilityMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionProductAvailabilityMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionProductAvailabilityMapper newInstance() {
        return new OrionProductAvailabilityMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionProductAvailabilityMapper m4get() {
        return newInstance();
    }
}
