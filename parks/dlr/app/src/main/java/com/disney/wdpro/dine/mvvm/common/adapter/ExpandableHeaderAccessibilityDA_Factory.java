package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ExpandableHeaderAccessibilityDA_Factory implements e<ExpandableHeaderAccessibilityDA> {

    private static final class InstanceHolder {
        static final ExpandableHeaderAccessibilityDA_Factory INSTANCE = new ExpandableHeaderAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ExpandableHeaderAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ExpandableHeaderAccessibilityDA newInstance() {
        return new ExpandableHeaderAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExpandableHeaderAccessibilityDA m205get() {
        return newInstance();
    }
}
