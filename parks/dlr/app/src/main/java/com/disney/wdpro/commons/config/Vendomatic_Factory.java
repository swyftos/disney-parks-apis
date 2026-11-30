package com.disney.wdpro.commons.config;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class Vendomatic_Factory implements tk0.e<Vendomatic> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private Vendomatic_Factory(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static Vendomatic_Factory create(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new Vendomatic_Factory(jVar, jVar2, jVar3);
    }

    public static Vendomatic newInstance(Context context, com.disney.wdpro.commons.n nVar, com.disney.wdpro.commons.utils.a aVar) {
        return new Vendomatic(context, nVar, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Vendomatic m65get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
