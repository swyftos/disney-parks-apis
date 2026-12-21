package com.disney.wdpro.ma.support.images.resource;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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
