package com.disney.wdpro.dine.mvvm.conflict.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CurrentConflictItemDA_Factory implements e<CurrentConflictItemDA> {
    private final j<CurrentConflictItemDA.ActionsListener> actionsListenerProvider;

    private CurrentConflictItemDA_Factory(j<CurrentConflictItemDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static CurrentConflictItemDA_Factory create(j<CurrentConflictItemDA.ActionsListener> jVar) {
        return new CurrentConflictItemDA_Factory(jVar);
    }

    public static CurrentConflictItemDA newInstance(CurrentConflictItemDA.ActionsListener actionsListener) {
        return new CurrentConflictItemDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CurrentConflictItemDA m272get() {
        return newInstance((CurrentConflictItemDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
