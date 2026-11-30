package com.disney.wdpro.dinecheckin.checkin.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class CheckInTextAccessibilityViewBinder_Factory implements e<CheckInTextAccessibilityViewBinder> {

    private static final class InstanceHolder {
        static final CheckInTextAccessibilityViewBinder_Factory INSTANCE = new CheckInTextAccessibilityViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static CheckInTextAccessibilityViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CheckInTextAccessibilityViewBinder newInstance() {
        return new CheckInTextAccessibilityViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInTextAccessibilityViewBinder m10get() {
        return newInstance();
    }
}
