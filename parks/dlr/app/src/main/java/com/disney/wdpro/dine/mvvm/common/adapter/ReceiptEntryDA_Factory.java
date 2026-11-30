package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReceiptEntryDA_Factory implements e<ReceiptEntryDA> {

    private static final class InstanceHolder {
        static final ReceiptEntryDA_Factory INSTANCE = new ReceiptEntryDA_Factory();

        private InstanceHolder() {
        }
    }

    public static ReceiptEntryDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ReceiptEntryDA newInstance() {
        return new ReceiptEntryDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReceiptEntryDA m211get() {
        return newInstance();
    }
}
