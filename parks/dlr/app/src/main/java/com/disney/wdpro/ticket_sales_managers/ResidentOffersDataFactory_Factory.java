package com.disney.wdpro.ticket_sales_managers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class ResidentOffersDataFactory_Factory implements e<ResidentOffersDataFactory> {

    private static final class InstanceHolder {
        static final ResidentOffersDataFactory_Factory INSTANCE = new ResidentOffersDataFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static ResidentOffersDataFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ResidentOffersDataFactory newInstance() {
        return new ResidentOffersDataFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResidentOffersDataFactory m8get() {
        return newInstance();
    }
}
