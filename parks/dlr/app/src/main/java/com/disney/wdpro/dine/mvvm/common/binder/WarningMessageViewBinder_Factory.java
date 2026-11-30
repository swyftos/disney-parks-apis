package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class WarningMessageViewBinder_Factory implements e<WarningMessageViewBinder> {

    private static final class InstanceHolder {
        static final WarningMessageViewBinder_Factory INSTANCE = new WarningMessageViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static WarningMessageViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WarningMessageViewBinder newInstance() {
        return new WarningMessageViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WarningMessageViewBinder m254get() {
        return newInstance();
    }
}
