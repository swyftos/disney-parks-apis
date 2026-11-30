package com.disney.wdpro.dine.mvvm.common.binder;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CenteredTextAccessibilityViewBinder_Factory implements e<CenteredTextAccessibilityViewBinder> {

    private static final class InstanceHolder {
        static final CenteredTextAccessibilityViewBinder_Factory INSTANCE = new CenteredTextAccessibilityViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static CenteredTextAccessibilityViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CenteredTextAccessibilityViewBinder newInstance() {
        return new CenteredTextAccessibilityViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CenteredTextAccessibilityViewBinder m242get() {
        return newInstance();
    }
}
