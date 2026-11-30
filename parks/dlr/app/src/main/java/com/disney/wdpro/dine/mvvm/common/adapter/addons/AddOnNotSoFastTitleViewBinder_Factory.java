package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastTitleViewBinder_Factory implements e<AddOnNotSoFastTitleViewBinder> {

    private static final class InstanceHolder {
        static final AddOnNotSoFastTitleViewBinder_Factory INSTANCE = new AddOnNotSoFastTitleViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnNotSoFastTitleViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnNotSoFastTitleViewBinder newInstance() {
        return new AddOnNotSoFastTitleViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnNotSoFastTitleViewBinder m220get() {
        return newInstance();
    }
}
