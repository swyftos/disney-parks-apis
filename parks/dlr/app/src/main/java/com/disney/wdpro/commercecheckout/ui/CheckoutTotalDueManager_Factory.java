package com.disney.wdpro.commercecheckout.ui;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutTotalDueManager_Factory implements e<CheckoutTotalDueManager> {

    private static final class InstanceHolder {
        static final CheckoutTotalDueManager_Factory INSTANCE = new CheckoutTotalDueManager_Factory();

        private InstanceHolder() {
        }
    }

    public static CheckoutTotalDueManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CheckoutTotalDueManager newInstance() {
        return new CheckoutTotalDueManager();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutTotalDueManager m26get() {
        return newInstance();
    }
}
