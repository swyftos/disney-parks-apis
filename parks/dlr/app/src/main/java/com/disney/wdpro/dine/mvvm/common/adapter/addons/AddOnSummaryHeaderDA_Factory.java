package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryHeaderDA_Factory implements e<AddOnSummaryHeaderDA> {

    private static final class InstanceHolder {
        static final AddOnSummaryHeaderDA_Factory INSTANCE = new AddOnSummaryHeaderDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryHeaderDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryHeaderDA newInstance() {
        return new AddOnSummaryHeaderDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryHeaderDA m224get() {
        return newInstance();
    }
}
