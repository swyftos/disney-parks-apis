package com.disney.wdpro.dine.mvvm.conflict.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SingleConflictItemDA_Factory implements e<SingleConflictItemDA> {
    private final j<SingleConflictItemDA.ActionsListener> actionsListenerProvider;

    private SingleConflictItemDA_Factory(j<SingleConflictItemDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static SingleConflictItemDA_Factory create(j<SingleConflictItemDA.ActionsListener> jVar) {
        return new SingleConflictItemDA_Factory(jVar);
    }

    public static SingleConflictItemDA newInstance(SingleConflictItemDA.ActionsListener actionsListener) {
        return new SingleConflictItemDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SingleConflictItemDA m275get() {
        return newInstance((SingleConflictItemDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
