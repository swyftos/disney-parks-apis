package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class ta implements tk0.e<TicketsAndPassesConfiguration> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.dlr.l> dlrNavigationEntriesProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final ra module;

    private ta(ra raVar, tk0.j<Context> jVar, tk0.j<DLRSecretConfig> jVar2, tk0.j<com.disney.wdpro.dlr.l> jVar3) {
        this.module = raVar;
        this.contextProvider = jVar;
        this.dlrSecretConfigProvider = jVar2;
        this.dlrNavigationEntriesProvider = jVar3;
    }

    public static ta a(ra raVar, tk0.j<Context> jVar, tk0.j<DLRSecretConfig> jVar2, tk0.j<com.disney.wdpro.dlr.l> jVar3) {
        return new ta(raVar, jVar, jVar2, jVar3);
    }

    public static TicketsAndPassesConfiguration c(ra raVar, Context context, DLRSecretConfig dLRSecretConfig, sk0.a<com.disney.wdpro.dlr.l> aVar) {
        return (TicketsAndPassesConfiguration) tk0.i.e(raVar.a(context, dLRSecretConfig, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesConfiguration get() {
        return c(this.module, (Context) this.contextProvider.get(), (DLRSecretConfig) this.dlrSecretConfigProvider.get(), tk0.d.c(this.dlrNavigationEntriesProvider));
    }
}
