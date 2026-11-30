package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CenteredTextViewBinder_Factory implements e<CenteredTextViewBinder> {

    private static final class InstanceHolder {
        static final CenteredTextViewBinder_Factory INSTANCE = new CenteredTextViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static CenteredTextViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CenteredTextViewBinder newInstance() {
        return new CenteredTextViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CenteredTextViewBinder m243get() {
        return newInstance();
    }
}
