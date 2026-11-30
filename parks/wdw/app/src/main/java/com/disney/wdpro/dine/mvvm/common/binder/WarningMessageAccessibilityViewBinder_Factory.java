package com.disney.wdpro.dine.mvvm.common.binder;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class WarningMessageAccessibilityViewBinder_Factory implements e<WarningMessageAccessibilityViewBinder> {

    private static final class InstanceHolder {
        static final WarningMessageAccessibilityViewBinder_Factory INSTANCE = new WarningMessageAccessibilityViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static WarningMessageAccessibilityViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WarningMessageAccessibilityViewBinder newInstance() {
        return new WarningMessageAccessibilityViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WarningMessageAccessibilityViewBinder m316get() {
        return newInstance();
    }
}
