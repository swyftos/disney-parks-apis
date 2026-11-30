package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.analytics.AnalyticsManager;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketsAndPassesModule_ProvideAnalyticsManagerFactory implements jm0.e<AnalyticsManager> {
    private final TicketsAndPassesModule module;
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private TicketsAndPassesModule_ProvideAnalyticsManagerFactory(TicketsAndPassesModule ticketsAndPassesModule, j<TicketsAndPassesConfiguration> jVar) {
        this.module = ticketsAndPassesModule;
        this.ticketsAndPassesConfigurationProvider = jVar;
    }

    public static TicketsAndPassesModule_ProvideAnalyticsManagerFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<TicketsAndPassesConfiguration> jVar) {
        return new TicketsAndPassesModule_ProvideAnalyticsManagerFactory(ticketsAndPassesModule, jVar);
    }

    public static AnalyticsManager provideAnalyticsManager(TicketsAndPassesModule ticketsAndPassesModule, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        return (AnalyticsManager) jm0.i.e(ticketsAndPassesModule.provideAnalyticsManager(ticketsAndPassesConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsManager m139get() {
        return provideAnalyticsManager(this.module, (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
    }
}
