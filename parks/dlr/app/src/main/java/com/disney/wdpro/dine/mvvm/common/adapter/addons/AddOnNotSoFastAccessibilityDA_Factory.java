package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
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
    public AddOnNotSoFastAccessibilityDA m219get() {
        return newInstance();
    }
}
