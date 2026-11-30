package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SimpleTextDelegateAdapter_Factory implements e<SimpleTextDelegateAdapter> {

    private static final class InstanceHolder {
        static final SimpleTextDelegateAdapter_Factory INSTANCE = new SimpleTextDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleTextDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleTextDelegateAdapter newInstance() {
        return new SimpleTextDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleTextDelegateAdapter m214get() {
        return newInstance();
    }
}
