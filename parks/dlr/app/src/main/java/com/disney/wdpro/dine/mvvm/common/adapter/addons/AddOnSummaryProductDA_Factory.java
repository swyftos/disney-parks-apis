package com.disney.wdpro.dine.mvvm.common.adapter.addons;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSummaryProductDA_Factory implements e<AddOnSummaryProductDA> {

    private static final class InstanceHolder {
        static final AddOnSummaryProductDA_Factory INSTANCE = new AddOnSummaryProductDA_Factory();

        private InstanceHolder() {
        }
    }

    public static AddOnSummaryProductDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AddOnSummaryProductDA newInstance() {
        return new AddOnSummaryProductDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSummaryProductDA m226get() {
        return newInstance();
    }
}
