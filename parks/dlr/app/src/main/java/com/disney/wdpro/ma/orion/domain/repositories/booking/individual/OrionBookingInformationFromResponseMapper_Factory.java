package com.disney.wdpro.ma.orion.domain.repositories.booking.individual;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionBookingInformationFromResponseMapper_Factory implements e<OrionBookingInformationFromResponseMapper> {

    private static final class InstanceHolder {
        static final OrionBookingInformationFromResponseMapper_Factory INSTANCE = new OrionBookingInformationFromResponseMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionBookingInformationFromResponseMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionBookingInformationFromResponseMapper newInstance() {
        return new OrionBookingInformationFromResponseMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookingInformationFromResponseMapper m14get() {
        return newInstance();
    }
}
