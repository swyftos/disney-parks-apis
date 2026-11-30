package com.disney.wdpro.ma.das.domain.repositories.availability.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class SingleExperienceAvailabilityResponseForGuestsMapper_Factory implements e<SingleExperienceAvailabilityResponseForGuestsMapper> {

    private static final class InstanceHolder {
        static final SingleExperienceAvailabilityResponseForGuestsMapper_Factory INSTANCE = new SingleExperienceAvailabilityResponseForGuestsMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static SingleExperienceAvailabilityResponseForGuestsMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SingleExperienceAvailabilityResponseForGuestsMapper newInstance() {
        return new SingleExperienceAvailabilityResponseForGuestsMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SingleExperienceAvailabilityResponseForGuestsMapper m12get() {
        return newInstance();
    }
}
