package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MAColorDrawableFactory_Factory implements e<MAColorDrawableFactory> {

    private static final class InstanceHolder {
        static final MAColorDrawableFactory_Factory INSTANCE = new MAColorDrawableFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static MAColorDrawableFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAColorDrawableFactory newInstance() {
        return new MAColorDrawableFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAColorDrawableFactory m4get() {
        return newInstance();
    }
}
