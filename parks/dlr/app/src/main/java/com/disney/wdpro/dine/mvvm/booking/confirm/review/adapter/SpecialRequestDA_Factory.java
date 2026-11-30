package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SpecialRequestDA_Factory implements tk0.e<SpecialRequestDA> {
    private final j<SpecialRequestDA.ActionsListener> actionsListenerProvider;

    private SpecialRequestDA_Factory(j<SpecialRequestDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static SpecialRequestDA_Factory create(j<SpecialRequestDA.ActionsListener> jVar) {
        return new SpecialRequestDA_Factory(jVar);
    }

    public static SpecialRequestDA newInstance(SpecialRequestDA.ActionsListener actionsListener) {
        return new SpecialRequestDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestDA m150get() {
        return newInstance((SpecialRequestDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
