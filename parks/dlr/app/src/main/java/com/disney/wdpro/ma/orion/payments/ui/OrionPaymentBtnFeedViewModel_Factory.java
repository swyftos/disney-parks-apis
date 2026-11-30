package com.disney.wdpro.ma.orion.payments.ui;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionPaymentBtnFeedViewModel_Factory implements e<OrionPaymentBtnFeedViewModel> {

    private static final class InstanceHolder {
        static final OrionPaymentBtnFeedViewModel_Factory INSTANCE = new OrionPaymentBtnFeedViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionPaymentBtnFeedViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionPaymentBtnFeedViewModel newInstance() {
        return new OrionPaymentBtnFeedViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentBtnFeedViewModel m19get() {
        return newInstance();
    }
}
