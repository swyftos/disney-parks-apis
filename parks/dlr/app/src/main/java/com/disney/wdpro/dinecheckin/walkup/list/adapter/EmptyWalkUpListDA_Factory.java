package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class EmptyWalkUpListDA_Factory implements e<EmptyWalkUpListDA> {

    private static final class InstanceHolder {
        static final EmptyWalkUpListDA_Factory INSTANCE = new EmptyWalkUpListDA_Factory();

        private InstanceHolder() {
        }
    }

    public static EmptyWalkUpListDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static EmptyWalkUpListDA newInstance() {
        return new EmptyWalkUpListDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EmptyWalkUpListDA m183get() {
        return newInstance();
    }
}
