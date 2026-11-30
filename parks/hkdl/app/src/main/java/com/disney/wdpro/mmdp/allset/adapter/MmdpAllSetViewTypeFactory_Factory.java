package com.disney.wdpro.mmdp.allset.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAllSetViewTypeFactory_Factory implements e<MmdpAllSetViewTypeFactory> {

    private static final class InstanceHolder {
        static final MmdpAllSetViewTypeFactory_Factory INSTANCE = new MmdpAllSetViewTypeFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpAllSetViewTypeFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpAllSetViewTypeFactory newInstance() {
        return new MmdpAllSetViewTypeFactory();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAllSetViewTypeFactory m1get() {
        return newInstance();
    }
}
