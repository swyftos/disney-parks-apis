package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class PaymentInfoDA_Factory implements tk0.e<PaymentInfoDA> {
    private final j<PaymentInfoDA.ActionsListener> actionsListenerProvider;

    private PaymentInfoDA_Factory(j<PaymentInfoDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static PaymentInfoDA_Factory create(j<PaymentInfoDA.ActionsListener> jVar) {
        return new PaymentInfoDA_Factory(jVar);
    }

    public static PaymentInfoDA newInstance(PaymentInfoDA.ActionsListener actionsListener) {
        return new PaymentInfoDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentInfoDA m149get() {
        return newInstance((PaymentInfoDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
