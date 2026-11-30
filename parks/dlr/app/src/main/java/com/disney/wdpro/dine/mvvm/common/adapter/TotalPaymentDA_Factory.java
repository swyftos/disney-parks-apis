package com.disney.wdpro.dine.mvvm.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class TotalPaymentDA_Factory implements e<TotalPaymentDA> {

    private static final class InstanceHolder {
        static final TotalPaymentDA_Factory INSTANCE = new TotalPaymentDA_Factory();

        private InstanceHolder() {
        }
    }

    public static TotalPaymentDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TotalPaymentDA newInstance() {
        return new TotalPaymentDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TotalPaymentDA m216get() {
        return newInstance();
    }
}
