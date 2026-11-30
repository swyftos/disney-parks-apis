package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnFooterViewBinder_Factory implements e<AddOnFooterViewBinder> {

    private static final class InstanceHolder {
        static final AddOnFooterViewBinder_Factory INSTANCE = new AddOnFooterViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnFooterViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnFooterViewBinder newInstance() {
        return new AddOnFooterViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnFooterViewBinder m104get() {
        return newInstance();
    }
}
