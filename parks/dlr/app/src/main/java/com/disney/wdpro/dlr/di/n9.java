package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class n9 implements tk0.e<PhotoPassConfig> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.dlr.l> dlrNavigationEntriesProvider;
    private final l9 module;
    private final tk0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private n9(l9 l9Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dlr.l> jVar2, tk0.j<TicketsAndPassesConfiguration> jVar3) {
        this.module = l9Var;
        this.contextProvider = jVar;
        this.dlrNavigationEntriesProvider = jVar2;
        this.ticketsAndPassesConfigurationProvider = jVar3;
    }

    public static n9 a(l9 l9Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.dlr.l> jVar2, tk0.j<TicketsAndPassesConfiguration> jVar3) {
        return new n9(l9Var, jVar, jVar2, jVar3);
    }

    public static PhotoPassConfig c(l9 l9Var, Context context, com.disney.wdpro.dlr.l lVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        return (PhotoPassConfig) tk0.i.e(l9Var.c(context, lVar, ticketsAndPassesConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PhotoPassConfig get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.dlr.l) this.dlrNavigationEntriesProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
    }
}
