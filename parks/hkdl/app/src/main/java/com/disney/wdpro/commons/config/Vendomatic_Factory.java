package com.disney.wdpro.commons.config;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class Vendomatic_Factory implements dl0.e<Vendomatic> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private Vendomatic_Factory(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<bp.a> jVar3) {
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static Vendomatic_Factory create(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.n> jVar2, dl0.j<bp.a> jVar3) {
        return new Vendomatic_Factory(jVar, jVar2, jVar3);
    }

    public static Vendomatic newInstance(Context context, com.disney.wdpro.commons.n nVar, bp.a aVar) {
        return new Vendomatic(context, nVar, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Vendomatic m241get() {
        return newInstance((Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (bp.a) this.appVersionUtilsProvider.get());
    }
}
