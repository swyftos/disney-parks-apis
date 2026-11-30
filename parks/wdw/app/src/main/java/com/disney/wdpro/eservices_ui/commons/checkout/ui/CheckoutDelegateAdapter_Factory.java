package com.disney.wdpro.eservices_ui.commons.checkout.ui;

import jm0.e;

/* JADX INFO: loaded from: classes36.dex */
public final class CheckoutDelegateAdapter_Factory implements e<CheckoutDelegateAdapter> {

    private static final class InstanceHolder {
        static final CheckoutDelegateAdapter_Factory INSTANCE = new CheckoutDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static CheckoutDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CheckoutDelegateAdapter newInstance() {
        return new CheckoutDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutDelegateAdapter m278get() {
        return newInstance();
    }
}
