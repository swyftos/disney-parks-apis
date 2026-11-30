package com.disney.wdpro.ticketcommerce.mvp.utils;

import jm0.e;

/* JADX INFO: loaded from: classes28.dex */
public final class KProductListingFactory_Factory implements e<KProductListingFactory> {

    private static final class InstanceHolder {
        static final KProductListingFactory_Factory INSTANCE = new KProductListingFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static KProductListingFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static KProductListingFactory newInstance() {
        return new KProductListingFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KProductListingFactory m78get() {
        return newInstance();
    }
}
