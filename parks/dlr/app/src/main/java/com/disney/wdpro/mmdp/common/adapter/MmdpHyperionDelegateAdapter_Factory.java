package com.disney.wdpro.mmdp.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpHyperionDelegateAdapter_Factory implements e<MmdpHyperionDelegateAdapter> {

    private static final class InstanceHolder {
        static final MmdpHyperionDelegateAdapter_Factory INSTANCE = new MmdpHyperionDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpHyperionDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpHyperionDelegateAdapter newInstance() {
        return new MmdpHyperionDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpHyperionDelegateAdapter m45get() {
        return newInstance();
    }
}
