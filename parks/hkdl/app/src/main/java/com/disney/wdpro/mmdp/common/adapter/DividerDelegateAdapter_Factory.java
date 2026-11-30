package com.disney.wdpro.mmdp.common.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class DividerDelegateAdapter_Factory implements e<DividerDelegateAdapter> {

    private static final class InstanceHolder {
        static final DividerDelegateAdapter_Factory INSTANCE = new DividerDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static DividerDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DividerDelegateAdapter newInstance() {
        return new DividerDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DividerDelegateAdapter m40get() {
        return newInstance();
    }
}
