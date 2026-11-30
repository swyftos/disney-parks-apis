package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class LinkedGuestUtils_Factory implements dl0.e<LinkedGuestUtils> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private LinkedGuestUtils_Factory(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static LinkedGuestUtils_Factory create(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2) {
        return new LinkedGuestUtils_Factory(jVar, jVar2);
    }

    public static LinkedGuestUtils newInstance(Context context, com.disney.wdpro.commons.n nVar) {
        return new LinkedGuestUtils(context, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkedGuestUtils m249get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
