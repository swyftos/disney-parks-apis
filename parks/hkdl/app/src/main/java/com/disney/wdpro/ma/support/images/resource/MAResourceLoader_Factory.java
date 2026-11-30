package com.disney.wdpro.ma.support.images.resource;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class MAResourceLoader_Factory implements e<MAResourceLoader> {

    private static final class InstanceHolder {
        static final MAResourceLoader_Factory INSTANCE = new MAResourceLoader_Factory();

        private InstanceHolder() {
        }
    }

    public static MAResourceLoader_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAResourceLoader newInstance() {
        return new MAResourceLoader();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAResourceLoader m22get() {
        return newInstance();
    }
}
