package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class SimpleTextDA_Factory implements e<SimpleTextDA> {

    private static final class InstanceHolder {
        static final SimpleTextDA_Factory INSTANCE = new SimpleTextDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleTextDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleTextDA newInstance() {
        return new SimpleTextDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleTextDA m136get() {
        return newInstance();
    }
}
