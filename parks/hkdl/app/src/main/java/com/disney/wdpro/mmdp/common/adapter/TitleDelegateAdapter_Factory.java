package com.disney.wdpro.mmdp.common.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class TitleDelegateAdapter_Factory implements e<TitleDelegateAdapter> {

    private static final class InstanceHolder {
        static final TitleDelegateAdapter_Factory INSTANCE = new TitleDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static TitleDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TitleDelegateAdapter newInstance() {
        return new TitleDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TitleDelegateAdapter m54get() {
        return newInstance();
    }
}
