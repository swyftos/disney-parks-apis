package com.disney.wdpro.ticketcommerce.mvp.utils;

import jm0.e;

/* JADX INFO: loaded from: classes28.dex */
public final class KModelFactory_Factory implements e<KModelFactory> {

    private static final class InstanceHolder {
        static final KModelFactory_Factory INSTANCE = new KModelFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static KModelFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static KModelFactory newInstance() {
        return new KModelFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public KModelFactory m77get() {
        return newInstance();
    }
}
