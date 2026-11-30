package com.disney.wdpro.dine.mvvm.conflict.adapter;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public DoubleConflictItemDA m338get() {
        return newInstance((DoubleConflictItemDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
