package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SimpleTextAccessibilityDA_Factory implements e<SimpleTextAccessibilityDA> {

    private static final class InstanceHolder {
        static final SimpleTextAccessibilityDA_Factory INSTANCE = new SimpleTextAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleTextAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleTextAccessibilityDA newInstance() {
        return new SimpleTextAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleTextAccessibilityDA m213get() {
        return newInstance();
    }
}
