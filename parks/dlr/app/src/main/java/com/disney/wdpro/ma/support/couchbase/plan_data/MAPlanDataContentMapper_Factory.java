package com.disney.wdpro.ma.support.couchbase.plan_data;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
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
