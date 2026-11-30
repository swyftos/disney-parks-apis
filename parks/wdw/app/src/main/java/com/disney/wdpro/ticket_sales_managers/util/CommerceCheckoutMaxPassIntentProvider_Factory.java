package com.disney.wdpro.ticket_sales_managers.util;

import jm0.e;

/* JADX INFO: loaded from: classes13.dex */
public final class CommerceCheckoutMaxPassIntentProvider_Factory implements e<CommerceCheckoutMaxPassIntentProvider> {

    private static final class InstanceHolder {
        static final CommerceCheckoutMaxPassIntentProvider_Factory INSTANCE = new CommerceCheckoutMaxPassIntentProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static CommerceCheckoutMaxPassIntentProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CommerceCheckoutMaxPassIntentProvider newInstance() {
        return new CommerceCheckoutMaxPassIntentProvider();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutMaxPassIntentProvider m42get() {
        return newInstance();
    }
}
