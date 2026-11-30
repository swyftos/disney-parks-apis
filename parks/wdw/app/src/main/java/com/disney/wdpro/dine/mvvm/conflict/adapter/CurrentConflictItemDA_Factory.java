package com.disney.wdpro.dine.mvvm.conflict.adapter;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public CurrentConflictItemDA m336get() {
        return newInstance((CurrentConflictItemDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
