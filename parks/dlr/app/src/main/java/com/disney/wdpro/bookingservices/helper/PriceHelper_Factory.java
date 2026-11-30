package com.disney.wdpro.bookingservices.helper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class PriceHelper_Factory implements e<PriceHelper> {

    private static final class InstanceHolder {
        static final PriceHelper_Factory INSTANCE = new PriceHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static PriceHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PriceHelper newInstance() {
        return new PriceHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PriceHelper m3get() {
        return newInstance();
    }
}
