package com.disney.wdpro.ma.das.domain.repositories.detail.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasBookingDetailResponseMapper_Factory implements e<DasBookingDetailResponseMapper> {

    private static final class InstanceHolder {
        static final DasBookingDetailResponseMapper_Factory INSTANCE = new DasBookingDetailResponseMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DasBookingDetailResponseMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DasBookingDetailResponseMapper newInstance() {
        return new DasBookingDetailResponseMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingDetailResponseMapper m264get() {
        return newInstance();
    }
}
