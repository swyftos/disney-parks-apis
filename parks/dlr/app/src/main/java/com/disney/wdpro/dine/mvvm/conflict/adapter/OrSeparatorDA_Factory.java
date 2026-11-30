package com.disney.wdpro.dine.mvvm.conflict.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class OrSeparatorDA_Factory implements e<OrSeparatorDA> {

    private static final class InstanceHolder {
        static final OrSeparatorDA_Factory INSTANCE = new OrSeparatorDA_Factory();

        private InstanceHolder() {
        }
    }

    public static OrSeparatorDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrSeparatorDA newInstance() {
        return new OrSeparatorDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrSeparatorDA m274get() {
        return newInstance();
    }
}
