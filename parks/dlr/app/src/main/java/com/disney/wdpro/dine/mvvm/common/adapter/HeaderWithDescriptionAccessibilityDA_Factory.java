package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class HeaderWithDescriptionAccessibilityDA_Factory implements e<HeaderWithDescriptionAccessibilityDA> {

    private static final class InstanceHolder {
        static final HeaderWithDescriptionAccessibilityDA_Factory INSTANCE = new HeaderWithDescriptionAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static HeaderWithDescriptionAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HeaderWithDescriptionAccessibilityDA newInstance() {
        return new HeaderWithDescriptionAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderWithDescriptionAccessibilityDA m208get() {
        return newInstance();
    }
}
