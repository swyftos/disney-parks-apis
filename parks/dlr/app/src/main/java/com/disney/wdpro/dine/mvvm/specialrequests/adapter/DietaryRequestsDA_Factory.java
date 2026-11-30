package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DietaryRequestsDA_Factory implements tk0.e<DietaryRequestsDA> {
    private final j<DietaryRequestsDA.ActionsListener> actionsListenerProvider;

    private DietaryRequestsDA_Factory(j<DietaryRequestsDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static DietaryRequestsDA_Factory create(j<DietaryRequestsDA.ActionsListener> jVar) {
        return new DietaryRequestsDA_Factory(jVar);
    }

    public static DietaryRequestsDA newInstance(DietaryRequestsDA.ActionsListener actionsListener) {
        return new DietaryRequestsDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DietaryRequestsDA m446get() {
        return newInstance((DietaryRequestsDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
