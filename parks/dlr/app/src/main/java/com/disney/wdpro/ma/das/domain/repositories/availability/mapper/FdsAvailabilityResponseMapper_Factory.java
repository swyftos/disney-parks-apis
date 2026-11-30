package com.disney.wdpro.ma.das.domain.repositories.availability.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FdsAvailabilityResponseMapper_Factory implements e<FdsAvailabilityResponseMapper> {

    private static final class InstanceHolder {
        static final FdsAvailabilityResponseMapper_Factory INSTANCE = new FdsAvailabilityResponseMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static FdsAvailabilityResponseMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FdsAvailabilityResponseMapper newInstance() {
        return new FdsAvailabilityResponseMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsAvailabilityResponseMapper m257get() {
        return newInstance();
    }
}
