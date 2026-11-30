package com.disney.wdpro.commons.config;

import android.content.Context;

/* JADX INFO: loaded from: classes35.dex */
public final class Vendomatic_Factory implements jm0.e<Vendomatic> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private Vendomatic_Factory(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static Vendomatic_Factory create(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.n> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new Vendomatic_Factory(jVar, jVar2, jVar3);
    }

    public static Vendomatic newInstance(Context context, com.disney.wdpro.commons.n nVar, com.disney.wdpro.commons.utils.a aVar) {
        return new Vendomatic(context, nVar, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Vendomatic m101get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
