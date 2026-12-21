package com.disney.wdpro.ma.support.images.peptasia;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MAFontDrawableCropStrategyFactory_Factory implements Factory<MAFontDrawableCropStrategyFactory> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFontDrawableCropStrategyFactory m9780get() {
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
