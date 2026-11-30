package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class SimpleHeaderDA_Factory implements e<SimpleHeaderDA> {

    private static final class InstanceHolder {
        static final SimpleHeaderDA_Factory INSTANCE = new SimpleHeaderDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleHeaderDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleHeaderDA newInstance() {
        return new SimpleHeaderDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleHeaderDA m133get() {
        return newInstance();
    }
}
