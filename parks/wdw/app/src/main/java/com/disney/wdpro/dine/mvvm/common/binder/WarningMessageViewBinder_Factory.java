package com.disney.wdpro.dine.mvvm.common.binder;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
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
    public WarningMessageViewBinder m317get() {
        return newInstance();
    }
}
