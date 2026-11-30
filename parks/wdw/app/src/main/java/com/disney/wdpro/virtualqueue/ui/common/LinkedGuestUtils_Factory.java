package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: classes30.dex */
public final class LinkedGuestUtils_Factory implements jm0.e<LinkedGuestUtils> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private LinkedGuestUtils_Factory(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static LinkedGuestUtils_Factory create(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2) {
        return new LinkedGuestUtils_Factory(jVar, jVar2);
    }

    public static LinkedGuestUtils newInstance(Context context, com.disney.wdpro.commons.n nVar) {
        return new LinkedGuestUtils(context, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkedGuestUtils m135get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
