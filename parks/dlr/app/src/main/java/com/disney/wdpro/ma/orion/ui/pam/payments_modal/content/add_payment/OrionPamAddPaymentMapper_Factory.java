package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.add_payment;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamAddPaymentMapper_Factory implements e<OrionPamAddPaymentMapper> {

    private static final class InstanceHolder {
        static final OrionPamAddPaymentMapper_Factory INSTANCE = new OrionPamAddPaymentMapper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPamAddPaymentMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPamAddPaymentMapper newInstance() {
        return new OrionPamAddPaymentMapper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamAddPaymentMapper m566get() {
        return newInstance();
    }
}
