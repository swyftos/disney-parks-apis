package com.disney.wdpro.dine.mvvm.conflict.adapter;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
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
    public CurrentConflictItemAccessibilityDA m334get() {
        return newInstance();
    }
}
