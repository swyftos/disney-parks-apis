package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class LinkedGuestUtils_Factory implements tk0.e<LinkedGuestUtils> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private LinkedGuestUtils_Factory(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static LinkedGuestUtils_Factory create(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2) {
        return new LinkedGuestUtils_Factory(jVar, jVar2);
    }

    public static LinkedGuestUtils newInstance(Context context, com.disney.wdpro.commons.n nVar) {
        return new LinkedGuestUtils(context, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkedGuestUtils m232get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
