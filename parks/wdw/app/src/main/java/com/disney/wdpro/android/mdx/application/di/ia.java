package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class ia implements jm0.e<APCommerceConfiguration> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<GlobalResourceManager> globalResourceManagerProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final ha module;
    private final jm0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.n> wdwNavigationEntriesProvider;

    private ia(ha haVar, jm0.j<TicketsAndPassesConfiguration> jVar, jm0.j<Context> jVar2, jm0.j<c5> jVar3, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar4, jm0.j<GlobalResourceManager> jVar5) {
        this.module = haVar;
        this.ticketsAndPassesConfigurationProvider = jVar;
        this.contextProvider = jVar2;
        this.mdxSecretConfigProvider = jVar3;
        this.wdwNavigationEntriesProvider = jVar4;
        this.globalResourceManagerProvider = jVar5;
    }

    public static ia a(ha haVar, jm0.j<TicketsAndPassesConfiguration> jVar, jm0.j<Context> jVar2, jm0.j<c5> jVar3, jm0.j<com.disney.wdpro.android.mdx.application.n> jVar4, jm0.j<GlobalResourceManager> jVar5) {
        return new ia(haVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static APCommerceConfiguration c(ha haVar, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, Context context, c5 c5Var, com.disney.wdpro.android.mdx.application.n nVar, GlobalResourceManager globalResourceManager) {
        return (APCommerceConfiguration) jm0.i.e(haVar.a(ticketsAndPassesConfiguration, context, c5Var, nVar, globalResourceManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public APCommerceConfiguration get() {
        return c(this.module, (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (Context) this.contextProvider.get(), (c5) this.mdxSecretConfigProvider.get(), (com.disney.wdpro.android.mdx.application.n) this.wdwNavigationEntriesProvider.get(), (GlobalResourceManager) this.globalResourceManagerProvider.get());
    }
}
