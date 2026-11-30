package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnItemAccessibilityDA_Factory implements e<AddOnItemAccessibilityDA> {

    private static final class InstanceHolder {
        static final AddOnItemAccessibilityDA_Factory INSTANCE = new AddOnItemAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnItemAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnItemAccessibilityDA newInstance() {
        return new AddOnItemAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnItemAccessibilityDA m144get() {
        return newInstance();
    }
}
