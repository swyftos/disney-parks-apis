package com.disney.wdpro.android.mdx.application;

import android.content.Context;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.settings.y;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.TicketSalesHostContext;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<c5> mdxConfigProvider;
    private final jm0.j<y> salesSecretConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.h> ticketSalesAvailabilityProvider;
    private final jm0.j<TicketSalesHostContext> ticketSalesHostContextProvider;
    private final jm0.j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;

    private o(jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<y> jVar3, jm0.j<Vendomatic> jVar4, jm0.j<TicketsAndPassesConfiguration> jVar5, jm0.j<com.disney.wdpro.commons.h> jVar6, jm0.j<TicketSalesHostContext> jVar7, jm0.j<AuthenticationManager> jVar8) {
        this.contextProvider = jVar;
        this.mdxConfigProvider = jVar2;
        this.salesSecretConfigProvider = jVar3;
        this.vendomaticProvider = jVar4;
        this.ticketsAndPassesConfigurationProvider = jVar5;
        this.ticketSalesAvailabilityProvider = jVar6;
        this.ticketSalesHostContextProvider = jVar7;
        this.authenticationManagerProvider = jVar8;
    }

    public static o a(jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<y> jVar3, jm0.j<Vendomatic> jVar4, jm0.j<TicketsAndPassesConfiguration> jVar5, jm0.j<com.disney.wdpro.commons.h> jVar6, jm0.j<TicketSalesHostContext> jVar7, jm0.j<AuthenticationManager> jVar8) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static n c(Context context, c5 c5Var, y yVar, Vendomatic vendomatic, TicketsAndPassesConfiguration ticketsAndPassesConfiguration, com.disney.wdpro.commons.h hVar, TicketSalesHostContext ticketSalesHostContext, AuthenticationManager authenticationManager) {
        return new n(context, c5Var, yVar, vendomatic, ticketsAndPassesConfiguration, hVar, ticketSalesHostContext, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.contextProvider.get(), (c5) this.mdxConfigProvider.get(), (y) this.salesSecretConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get(), (com.disney.wdpro.commons.h) this.ticketSalesAvailabilityProvider.get(), (TicketSalesHostContext) this.ticketSalesHostContextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
