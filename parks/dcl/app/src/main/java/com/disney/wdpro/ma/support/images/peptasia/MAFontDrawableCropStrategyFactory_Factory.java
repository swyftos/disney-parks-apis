package com.disney.wdpro.ma.support.images.peptasia;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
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
