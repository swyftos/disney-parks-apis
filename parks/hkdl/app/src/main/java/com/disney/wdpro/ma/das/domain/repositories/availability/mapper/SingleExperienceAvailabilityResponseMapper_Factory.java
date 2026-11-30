package com.disney.wdpro.ma.das.domain.repositories.availability.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class SingleExperienceAvailabilityResponseMapper_Factory implements e<SingleExperienceAvailabilityResponseMapper> {

    private static final class InstanceHolder {
        static final SingleExperienceAvailabilityResponseMapper_Factory INSTANCE = new SingleExperienceAvailabilityResponseMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static SingleExperienceAvailabilityResponseMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SingleExperienceAvailabilityResponseMapper newInstance() {
        return new SingleExperienceAvailabilityResponseMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SingleExperienceAvailabilityResponseMapper m13get() {
        return newInstance();
    }
}
