package com.disney.wdpro.ma.support.couchbase.plan_data;

import jm0.e;

/* JADX INFO: loaded from: classes17.dex */
public final class MAPlanDataContentMapper_Factory implements e<MAPlanDataContentMapper> {

    private static final class InstanceHolder {
        static final MAPlanDataContentMapper_Factory INSTANCE = new MAPlanDataContentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static MAPlanDataContentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAPlanDataContentMapper newInstance() {
        return new MAPlanDataContentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPlanDataContentMapper m0get() {
        return newInstance();
    }
}
