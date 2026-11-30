package com.disney.wdpro.ma.support.images.peptasia;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MAFontDrawableCropStrategyFactory_Factory implements e<MAFontDrawableCropStrategyFactory> {

    private static final class InstanceHolder {
        static final MAFontDrawableCropStrategyFactory_Factory INSTANCE = new MAFontDrawableCropStrategyFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static MAFontDrawableCropStrategyFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAFontDrawableCropStrategyFactory newInstance() {
        return new MAFontDrawableCropStrategyFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFontDrawableCropStrategyFactory m19get() {
        return newInstance();
    }
}
