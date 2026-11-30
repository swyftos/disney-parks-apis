package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnNotSoFastAccessibilityDA_Factory implements e<AddOnNotSoFastAccessibilityDA> {

    private static final class InstanceHolder {
        static final AddOnNotSoFastAccessibilityDA_Factory INSTANCE = new AddOnNotSoFastAccessibilityDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnNotSoFastAccessibilityDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnNotSoFastAccessibilityDA newInstance() {
        return new AddOnNotSoFastAccessibilityDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnNotSoFastAccessibilityDA m274get() {
        return newInstance();
    }
}
