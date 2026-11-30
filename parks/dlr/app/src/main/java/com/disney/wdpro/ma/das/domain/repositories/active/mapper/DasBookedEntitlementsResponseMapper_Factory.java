package com.disney.wdpro.ma.das.domain.repositories.active.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasBookedEntitlementsResponseMapper_Factory implements e<DasBookedEntitlementsResponseMapper> {

    private static final class InstanceHolder {
        static final DasBookedEntitlementsResponseMapper_Factory INSTANCE = new DasBookedEntitlementsResponseMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DasBookedEntitlementsResponseMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DasBookedEntitlementsResponseMapper newInstance() {
        return new DasBookedEntitlementsResponseMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookedEntitlementsResponseMapper m252get() {
        return newInstance();
    }
}
