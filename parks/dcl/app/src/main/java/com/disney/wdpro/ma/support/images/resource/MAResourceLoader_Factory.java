package com.disney.wdpro.ma.support.images.resource;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class MAResourceLoader_Factory implements Factory<MAResourceLoader> {
    @Override // javax.inject.Provider
    public MAResourceLoader get() {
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
