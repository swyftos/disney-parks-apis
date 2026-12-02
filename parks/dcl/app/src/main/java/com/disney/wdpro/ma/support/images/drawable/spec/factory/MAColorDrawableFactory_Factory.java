package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MAColorDrawableFactory_Factory implements Factory<MAColorDrawableFactory> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAColorDrawableFactory m9775get() {
        return newInstance();
    }

    public static MAColorDrawableFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAColorDrawableFactory newInstance() {
        return new MAColorDrawableFactory();
    }

    private static final class InstanceHolder {
        private static final MAColorDrawableFactory_Factory INSTANCE = new MAColorDrawableFactory_Factory();

        private InstanceHolder() {
        }
    }
}
