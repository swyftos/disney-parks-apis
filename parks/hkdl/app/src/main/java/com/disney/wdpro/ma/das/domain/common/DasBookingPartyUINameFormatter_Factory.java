package com.disney.wdpro.ma.das.domain.common;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyUINameFormatter_Factory implements e<DasBookingPartyUINameFormatter> {

    private static final class InstanceHolder {
        static final DasBookingPartyUINameFormatter_Factory INSTANCE = new DasBookingPartyUINameFormatter_Factory();

        private InstanceHolder() {
        }
    }

    public static DasBookingPartyUINameFormatter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DasBookingPartyUINameFormatter newInstance() {
        return new DasBookingPartyUINameFormatter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyUINameFormatter m1get() {
        return newInstance();
    }
}
