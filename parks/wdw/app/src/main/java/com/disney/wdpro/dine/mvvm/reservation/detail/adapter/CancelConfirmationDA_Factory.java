package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class CancelConfirmationDA_Factory implements jm0.e<CancelConfirmationDA> {
    private final j<CancelConfirmationDA.ActionsListener> actionsListenerProvider;

    private CancelConfirmationDA_Factory(j<CancelConfirmationDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static CancelConfirmationDA_Factory create(j<CancelConfirmationDA.ActionsListener> jVar) {
        return new CancelConfirmationDA_Factory(jVar);
    }

    public static CancelConfirmationDA newInstance(CancelConfirmationDA.ActionsListener actionsListener) {
        return new CancelConfirmationDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CancelConfirmationDA m447get() {
        return newInstance((CancelConfirmationDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
