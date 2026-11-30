package com.disney.wdpro.dine.mvvm.conflict.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CurrentConflictItemAccessibilityDA_Factory implements e<CurrentConflictItemAccessibilityDA> {

    private static final class InstanceHolder {
        static final CurrentConflictItemAccessibilityDA_Factory INSTANCE = new CurrentConflictItemAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static CurrentConflictItemAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CurrentConflictItemAccessibilityDA newInstance() {
        return new CurrentConflictItemAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CurrentConflictItemAccessibilityDA m271get() {
        return newInstance();
    }
}
