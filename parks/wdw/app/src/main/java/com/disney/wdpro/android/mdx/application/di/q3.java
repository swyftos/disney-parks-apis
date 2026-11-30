package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.DasApiImpl;

/* JADX INFO: loaded from: classes32.dex */
public final class q3 implements jm0.e<DasApi> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<DasApiImpl> dasApiProvider;
    private final k3 module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private q3(k3 k3Var, jm0.j<com.disney.wdpro.commons.n> jVar, jm0.j<DasApiImpl> jVar2, jm0.j<Context> jVar3) {
        this.module = k3Var;
        this.parkAppConfigurationProvider = jVar;
        this.dasApiProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static q3 a(k3 k3Var, jm0.j<com.disney.wdpro.commons.n> jVar, jm0.j<DasApiImpl> jVar2, jm0.j<Context> jVar3) {
        return new q3(k3Var, jVar, jVar2, jVar3);
    }

    public static DasApi c(k3 k3Var, com.disney.wdpro.commons.n nVar, DasApiImpl dasApiImpl, Context context) {
        return (DasApi) jm0.i.e(k3Var.j(nVar, dasApiImpl, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DasApi get() {
        return c(this.module, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (DasApiImpl) this.dasApiProvider.get(), (Context) this.contextProvider.get());
    }
}
