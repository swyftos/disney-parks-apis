package com.disney.wdpro.ma.orion.domain.repositories.entitlement.mapper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionEntitlementBookingMapper_Factory implements e<OrionEntitlementBookingMapper> {

    private static final class InstanceHolder {
        static final OrionEntitlementBookingMapper_Factory INSTANCE = new OrionEntitlementBookingMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionEntitlementBookingMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionEntitlementBookingMapper newInstance() {
        return new OrionEntitlementBookingMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEntitlementBookingMapper m36get() {
        return newInstance();
    }
}
