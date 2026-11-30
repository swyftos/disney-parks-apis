package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SaveSpecialRequestsDA_Factory implements jm0.e<SaveSpecialRequestsDA> {
    private final j<SaveSpecialRequestsDA.ActionsListener> actionsListenerProvider;

    private SaveSpecialRequestsDA_Factory(j<SaveSpecialRequestsDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static SaveSpecialRequestsDA_Factory create(j<SaveSpecialRequestsDA.ActionsListener> jVar) {
        return new SaveSpecialRequestsDA_Factory(jVar);
    }

    public static SaveSpecialRequestsDA newInstance(SaveSpecialRequestsDA.ActionsListener actionsListener) {
        return new SaveSpecialRequestsDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SaveSpecialRequestsDA m530get() {
        return newInstance((SaveSpecialRequestsDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
