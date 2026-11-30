package com.disney.wdpro.ticketsandpasses.service.api.scriptlet;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class TicketSalesScriptletApiClientImpl_Factory implements e<TicketSalesScriptletApiClientImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<com.disney.wdpro.commons.x> timeProvider;

    private TicketSalesScriptletApiClientImpl_Factory(j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<n> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.timeProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static TicketSalesScriptletApiClientImpl_Factory create(j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<n> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        return new TicketSalesScriptletApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TicketSalesScriptletApiClientImpl newInstance(x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, com.disney.wdpro.commons.x xVar2, n nVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketSalesScriptletApiClientImpl(xVar, ticketsAndPassesEnvironment, xVar2, nVar, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesScriptletApiClientImpl m4get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (n) this.parkAppConfigurationProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
