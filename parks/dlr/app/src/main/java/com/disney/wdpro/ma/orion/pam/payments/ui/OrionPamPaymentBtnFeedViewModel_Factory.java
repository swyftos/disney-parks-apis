package com.disney.wdpro.ma.orion.pam.payments.ui;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamPaymentBtnFeedViewModel_Factory implements e<OrionPamPaymentBtnFeedViewModel> {

    private static final class InstanceHolder {
        static final OrionPamPaymentBtnFeedViewModel_Factory INSTANCE = new OrionPamPaymentBtnFeedViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPamPaymentBtnFeedViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPamPaymentBtnFeedViewModel newInstance() {
        return new OrionPamPaymentBtnFeedViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentBtnFeedViewModel m135get() {
        return newInstance();
    }
}
