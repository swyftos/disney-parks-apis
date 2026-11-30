package com.disney.wdpro.ma.support.images.peptasia;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class MAFontDrawableCropStrategyFactory_Factory implements Factory<MAFontDrawableCropStrategyFactory> {
    @Override // javax.inject.Provider
    public MAFontDrawableCropStrategyFactory get() {
        return newInstance();
    }

    public static MAFontDrawableCropStrategyFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAFontDrawableCropStrategyFactory newInstance() {
        return new MAFontDrawableCropStrategyFactory();
    }

    private static final class InstanceHolder {
        private static final MAFontDrawableCropStrategyFactory_Factory INSTANCE = new MAFontDrawableCropStrategyFactory_Factory();

        private InstanceHolder() {
        }
    }
}
