package com.disney.wdpro.ma.das.domain.repositories.availability.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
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
    public FdsAvailabilityResponseMapper m11get() {
        return newInstance();
    }
}
