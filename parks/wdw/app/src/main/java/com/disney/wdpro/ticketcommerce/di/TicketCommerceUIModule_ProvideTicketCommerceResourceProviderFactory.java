package com.disney.wdpro.ticketcommerce.di;

import android.content.Context;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideTicketCommerceResourceProviderFactory implements e<TicketCommerceResourceProvider> {
    private final j<Context> contextProvider;
    private final TicketCommerceUIModule module;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;

    private TicketCommerceUIModule_ProvideTicketCommerceResourceProviderFactory(TicketCommerceUIModule ticketCommerceUIModule, j<Context> jVar, j<TicketCommerceConfiguration> jVar2) {
        this.module = ticketCommerceUIModule;
        this.contextProvider = jVar;
        this.ticketCommerceConfigurationProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideTicketCommerceResourceProviderFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<Context> jVar, j<TicketCommerceConfiguration> jVar2) {
        return new TicketCommerceUIModule_ProvideTicketCommerceResourceProviderFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static TicketCommerceResourceProvider provideTicketCommerceResourceProvider(TicketCommerceUIModule ticketCommerceUIModule, Context context, TicketCommerceConfiguration ticketCommerceConfiguration) {
        return (TicketCommerceResourceProvider) i.e(ticketCommerceUIModule.provideTicketCommerceResourceProvider(context, ticketCommerceConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketCommerceResourceProvider m24get() {
        return provideTicketCommerceResourceProvider(this.module, (Context) this.contextProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get());
    }
}
