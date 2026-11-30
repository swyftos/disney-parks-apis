package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class f0 implements jm0.e<w.a> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final w module;
    private final jm0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.n> wdwNavigationEntriesProvider;

    private f0(w wVar, jm0.j<Context> jVar, jm0.j<TicketsAndPassesConfiguration> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar3, jm0.j<c5> jVar4, jm0.j<GlobalResourceManager> jVar5) {
        this.module = wVar;
        this.contextProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
        this.wdwNavigationEntriesProvider = jVar3;
        this.mdxSecretConfigProvider = jVar4;
        this.globalResourceManagerProvider = jVar5;
    }

    public static f0 a(w wVar, jm0.j<Context> jVar, jm0.j<TicketsAndPassesConfiguration> jVar2, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar3, jm0.j<c5> jVar4, jm0.j<GlobalResourceManager> jVar5) {
        return new f0(wVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static w.a c(w wVar, Context context, im0.a<TicketsAndPassesConfiguration> aVar, com.disney.wdpro.android.mdx.application.n nVar, c5 c5Var, GlobalResourceManager globalResourceManager) {
        return (w.a) jm0.i.e(wVar.i(context, aVar, nVar, c5Var, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w.a get() {
        return c(this.module, (Context) this.contextProvider.get(), jm0.d.c(this.ticketsAndPassesConfigurationProvider), (com.disney.wdpro.android.mdx.application.n) this.wdwNavigationEntriesProvider.get(), (c5) this.mdxSecretConfigProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
