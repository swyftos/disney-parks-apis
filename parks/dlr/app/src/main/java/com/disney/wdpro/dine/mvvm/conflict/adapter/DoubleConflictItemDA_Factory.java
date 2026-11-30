package com.disney.wdpro.dine.mvvm.conflict.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DoubleConflictItemDA_Factory implements e<DoubleConflictItemDA> {
    private final j<DoubleConflictItemDA.ActionsListener> actionsListenerProvider;

    private DoubleConflictItemDA_Factory(j<DoubleConflictItemDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static DoubleConflictItemDA_Factory create(j<DoubleConflictItemDA.ActionsListener> jVar) {
        return new DoubleConflictItemDA_Factory(jVar);
    }

    public static DoubleConflictItemDA newInstance(DoubleConflictItemDA.ActionsListener actionsListener) {
        return new DoubleConflictItemDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DoubleConflictItemDA m273get() {
        return newInstance((DoubleConflictItemDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
