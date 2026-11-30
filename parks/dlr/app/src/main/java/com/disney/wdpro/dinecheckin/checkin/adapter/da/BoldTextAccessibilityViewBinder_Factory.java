package com.disney.wdpro.dinecheckin.checkin.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class BoldTextAccessibilityViewBinder_Factory implements e<BoldTextAccessibilityViewBinder> {

    private static final class InstanceHolder {
        static final BoldTextAccessibilityViewBinder_Factory INSTANCE = new BoldTextAccessibilityViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static BoldTextAccessibilityViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BoldTextAccessibilityViewBinder newInstance() {
        return new BoldTextAccessibilityViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BoldTextAccessibilityViewBinder m12get() {
        return newInstance();
    }
}
