package com.disney.wdpro.sag.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoSectionNoticeDelegateAdapter_Factory implements e<ScanAndGoSectionNoticeDelegateAdapter> {

    private static final class InstanceHolder {
        static final ScanAndGoSectionNoticeDelegateAdapter_Factory INSTANCE = new ScanAndGoSectionNoticeDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static ScanAndGoSectionNoticeDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ScanAndGoSectionNoticeDelegateAdapter newInstance() {
        return new ScanAndGoSectionNoticeDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoSectionNoticeDelegateAdapter m145get() {
        return newInstance();
    }
}
