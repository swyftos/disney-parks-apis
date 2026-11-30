package com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter;

import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class GuestPoliciesDA_Factory implements jm0.e<GuestPoliciesDA> {
    private final j<GuestPoliciesDA.ActionsListener> actionsListenerProvider;

    private GuestPoliciesDA_Factory(j<GuestPoliciesDA.ActionsListener> jVar) {
        this.actionsListenerProvider = jVar;
    }

    public static GuestPoliciesDA_Factory create(j<GuestPoliciesDA.ActionsListener> jVar) {
        return new GuestPoliciesDA_Factory(jVar);
    }

    public static GuestPoliciesDA newInstance(GuestPoliciesDA.ActionsListener actionsListener) {
        return new GuestPoliciesDA(actionsListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestPoliciesDA m187get() {
        return newInstance((GuestPoliciesDA.ActionsListener) this.actionsListenerProvider.get());
    }
}
