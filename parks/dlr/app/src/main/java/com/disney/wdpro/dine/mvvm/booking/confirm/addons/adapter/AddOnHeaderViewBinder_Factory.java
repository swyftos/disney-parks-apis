package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnHeaderViewBinder_Factory implements e<AddOnHeaderViewBinder> {

    private static final class InstanceHolder {
        static final AddOnHeaderViewBinder_Factory INSTANCE = new AddOnHeaderViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnHeaderViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnHeaderViewBinder newInstance() {
        return new AddOnHeaderViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnHeaderViewBinder m105get() {
        return newInstance();
    }
}
