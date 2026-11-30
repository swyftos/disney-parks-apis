package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i4 implements tk0.e<DLRSecretConfig> {
    private final tk0.j<Context> contextProvider;
    private final a4 module;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private i4(a4 a4Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2) {
        this.module = a4Var;
        this.contextProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static i4 a(a4 a4Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.n> jVar2) {
        return new i4(a4Var, jVar, jVar2);
    }

    public static DLRSecretConfig c(a4 a4Var, Context context, com.disney.wdpro.commons.n nVar) {
        return (DLRSecretConfig) tk0.i.e(a4Var.i(context, nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DLRSecretConfig get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
