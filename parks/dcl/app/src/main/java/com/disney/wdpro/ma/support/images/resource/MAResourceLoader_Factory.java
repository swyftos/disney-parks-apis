package com.disney.wdpro.ma.support.images.resource;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MAResourceLoader_Factory implements Factory<MAResourceLoader> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAResourceLoader m9783get() {
        return newInstance();
    }

    public static MAResourceLoader_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAResourceLoader newInstance() {
        return new MAResourceLoader();
    }

    private static final class InstanceHolder {
        private static final MAResourceLoader_Factory INSTANCE = new MAResourceLoader_Factory();

        private InstanceHolder() {
        }
    }
}
