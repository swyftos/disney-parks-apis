package com.disney.wdpro.dinecheckin.checkin.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class BoldTextViewBinder_Factory implements e<BoldTextViewBinder> {

    private static final class InstanceHolder {
        static final BoldTextViewBinder_Factory INSTANCE = new BoldTextViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static BoldTextViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BoldTextViewBinder newInstance() {
        return new BoldTextViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BoldTextViewBinder m13get() {
        return newInstance();
    }
}
