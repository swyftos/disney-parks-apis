package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import jm0.e;

/* JADX INFO: loaded from: classes33.dex */
public final class CreditCardDA_Factory implements e<CreditCardDA> {

    private static final class InstanceHolder {
        static final CreditCardDA_Factory INSTANCE = new CreditCardDA_Factory();

        private InstanceHolder() {
        }
    }

    public static CreditCardDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CreditCardDA newInstance() {
        return new CreditCardDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreditCardDA m292get() {
        return newInstance();
    }
}
