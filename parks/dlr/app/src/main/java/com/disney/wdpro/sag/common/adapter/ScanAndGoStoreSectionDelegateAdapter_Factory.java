package com.disney.wdpro.sag.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoStoreSectionDelegateAdapter_Factory implements e<ScanAndGoStoreSectionDelegateAdapter> {

    private static final class InstanceHolder {
        static final ScanAndGoStoreSectionDelegateAdapter_Factory INSTANCE = new ScanAndGoStoreSectionDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static ScanAndGoStoreSectionDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScanAndGoStoreSectionDelegateAdapter newInstance() {
        return new ScanAndGoStoreSectionDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoStoreSectionDelegateAdapter m147get() {
        return newInstance();
    }
}
