package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.DasApiImpl;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class r1 implements tk0.e<DasApi> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<DasApiImpl> dasApiProvider;
    private final a1 module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private r1(a1 a1Var, tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<DasApiImpl> jVar2, tk0.j<Context> jVar3) {
        this.module = a1Var;
        this.parkAppConfigurationProvider = jVar;
        this.dasApiProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static r1 a(a1 a1Var, tk0.j<com.disney.wdpro.commons.n> jVar, tk0.j<DasApiImpl> jVar2, tk0.j<Context> jVar3) {
        return new r1(a1Var, jVar, jVar2, jVar3);
    }

    public static DasApi c(a1 a1Var, com.disney.wdpro.commons.n nVar, DasApiImpl dasApiImpl, Context context) {
        return (DasApi) tk0.i.e(a1Var.s(nVar, dasApiImpl, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DasApi get() {
        return c(this.module, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (DasApiImpl) this.dasApiProvider.get(), (Context) this.contextProvider.get());
    }
}
