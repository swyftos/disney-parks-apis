package com.disney.wdpro.bookingservices.dto.factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class ExpressCheckoutRequestDtoFactory_Factory implements e<ExpressCheckoutRequestDtoFactory> {

    private static final class InstanceHolder {
        static final ExpressCheckoutRequestDtoFactory_Factory INSTANCE = new ExpressCheckoutRequestDtoFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static ExpressCheckoutRequestDtoFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ExpressCheckoutRequestDtoFactory newInstance() {
        return new ExpressCheckoutRequestDtoFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExpressCheckoutRequestDtoFactory m2get() {
        return newInstance();
    }
}
