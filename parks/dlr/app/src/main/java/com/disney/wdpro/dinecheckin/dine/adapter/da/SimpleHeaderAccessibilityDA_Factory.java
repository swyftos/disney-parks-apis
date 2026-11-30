package com.disney.wdpro.dinecheckin.dine.adapter.da;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class SimpleHeaderAccessibilityDA_Factory implements e<SimpleHeaderAccessibilityDA> {

    private static final class InstanceHolder {
        static final SimpleHeaderAccessibilityDA_Factory INSTANCE = new SimpleHeaderAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleHeaderAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleHeaderAccessibilityDA newInstance() {
        return new SimpleHeaderAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleHeaderAccessibilityDA m131get() {
        return newInstance();
    }
}
