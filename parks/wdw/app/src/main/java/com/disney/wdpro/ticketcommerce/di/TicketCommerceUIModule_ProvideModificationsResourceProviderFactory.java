package com.disney.wdpro.ticketcommerce.di;

import android.content.Context;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.ui.util.provider.ModificationsResourceProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideModificationsResourceProviderFactory implements e<ModificationsResourceProvider> {
    private final j<Context> contextProvider;
    private final TicketCommerceUIModule module;
    private final j<TicketCommerceConfiguration> ticketCommerceConfigurationProvider;

    private TicketCommerceUIModule_ProvideModificationsResourceProviderFactory(TicketCommerceUIModule ticketCommerceUIModule, j<Context> jVar, j<TicketCommerceConfiguration> jVar2) {
        this.module = ticketCommerceUIModule;
        this.contextProvider = jVar;
        this.ticketCommerceConfigurationProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideModificationsResourceProviderFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<Context> jVar, j<TicketCommerceConfiguration> jVar2) {
        return new TicketCommerceUIModule_ProvideModificationsResourceProviderFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ModificationsResourceProvider provideModificationsResourceProvider(TicketCommerceUIModule ticketCommerceUIModule, Context context, TicketCommerceConfiguration ticketCommerceConfiguration) {
        return (ModificationsResourceProvider) i.e(ticketCommerceUIModule.provideModificationsResourceProvider(context, ticketCommerceConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModificationsResourceProvider m20get() {
        return provideModificationsResourceProvider(this.module, (Context) this.contextProvider.get(), (TicketCommerceConfiguration) this.ticketCommerceConfigurationProvider.get());
    }
}
