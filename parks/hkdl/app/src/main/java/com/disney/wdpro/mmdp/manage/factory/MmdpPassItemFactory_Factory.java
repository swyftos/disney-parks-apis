package com.disney.wdpro.mmdp.manage.factory;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpPassItemFactory_Factory implements e<MmdpPassItemFactory> {

    private static final class InstanceHolder {
        static final MmdpPassItemFactory_Factory INSTANCE = new MmdpPassItemFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpPassItemFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpPassItemFactory newInstance() {
        return new MmdpPassItemFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPassItemFactory m248get() {
        return newInstance();
    }
}
