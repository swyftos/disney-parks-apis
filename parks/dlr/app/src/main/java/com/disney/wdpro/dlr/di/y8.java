package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.opp.dine.common.OppConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class y8 implements tk0.e<OppConfiguration> {
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<Context> contextProvider;
    private final r8 module;
    private final tk0.j<DLRSecretConfig> secretConfigProvider;
    private final tk0.j<Vendomatic> vendomaticProvider;

    private y8(r8 r8Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.analytics.i> jVar2, tk0.j<DLRSecretConfig> jVar3, tk0.j<Vendomatic> jVar4) {
        this.module = r8Var;
        this.contextProvider = jVar;
        this.appInstanceIdProvider = jVar2;
        this.secretConfigProvider = jVar3;
        this.vendomaticProvider = jVar4;
    }

    public static y8 a(r8 r8Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.park.analytics.i> jVar2, tk0.j<DLRSecretConfig> jVar3, tk0.j<Vendomatic> jVar4) {
        return new y8(r8Var, jVar, jVar2, jVar3, jVar4);
    }

    public static OppConfiguration c(r8 r8Var, Context context, com.disney.wdpro.park.analytics.i iVar, DLRSecretConfig dLRSecretConfig, Vendomatic vendomatic) {
        return (OppConfiguration) tk0.i.e(r8Var.j(context, iVar, dLRSecretConfig, vendomatic));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OppConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (DLRSecretConfig) this.secretConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get());
    }
}
