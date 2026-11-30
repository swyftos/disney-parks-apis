package com.disney.wdpro.ma.support.itinerary.cache.mapper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class DlrGuestToEntitlementGuestDetailsMapper_Factory implements e<DlrGuestToEntitlementGuestDetailsMapper> {

    private static final class InstanceHolder {
        static final DlrGuestToEntitlementGuestDetailsMapper_Factory INSTANCE = new DlrGuestToEntitlementGuestDetailsMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static DlrGuestToEntitlementGuestDetailsMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DlrGuestToEntitlementGuestDetailsMapper newInstance() {
        return new DlrGuestToEntitlementGuestDetailsMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DlrGuestToEntitlementGuestDetailsMapper m0get() {
        return newInstance();
    }
}
