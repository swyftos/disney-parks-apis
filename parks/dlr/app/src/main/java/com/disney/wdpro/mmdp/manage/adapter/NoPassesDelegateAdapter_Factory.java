package com.disney.wdpro.mmdp.manage.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class NoPassesDelegateAdapter_Factory implements e<NoPassesDelegateAdapter> {

    private static final class InstanceHolder {
        static final NoPassesDelegateAdapter_Factory INSTANCE = new NoPassesDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static NoPassesDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoPassesDelegateAdapter newInstance() {
        return new NoPassesDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NoPassesDelegateAdapter m229get() {
        return newInstance();
    }
}
