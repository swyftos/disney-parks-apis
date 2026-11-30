package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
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
    public AddOnNotSoFastTitleViewBinder m275get() {
        return newInstance();
    }
}
