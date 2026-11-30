package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AboutSpecialRequestsDA_Factory implements jm0.e<AboutSpecialRequestsDA> {
    private final j<AboutSpecialRequestsDA.ActionsListener> actionsListenerProvider;

    private AboutSpecialRequestsDA_Factory(j<AboutSpecialRequestsDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static AboutSpecialRequestsDA_Factory create(j<AboutSpecialRequestsDA.ActionsListener> jVar) {
        return new AboutSpecialRequestsDA_Factory(jVar);
    }

    public static AboutSpecialRequestsDA newInstance(AboutSpecialRequestsDA.ActionsListener actionsListener) {
        return new AboutSpecialRequestsDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AboutSpecialRequestsDA m519get() {
        return newInstance((AboutSpecialRequestsDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
