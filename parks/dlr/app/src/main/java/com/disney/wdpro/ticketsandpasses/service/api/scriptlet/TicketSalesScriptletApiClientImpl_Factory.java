package com.disney.wdpro.ticketsandpasses.service.api.scriptlet;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesScriptletApiClientImpl_Factory implements e<TicketSalesScriptletApiClientImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<x> timeProvider;

    private TicketSalesScriptletApiClientImpl_Factory(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<x> jVar3, j<n> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.timeProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static TicketSalesScriptletApiClientImpl_Factory create(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<x> jVar3, j<n> jVar4, j<TnPClientServicesNewRelicCrashHelper> jVar5) {
        return new TicketSalesScriptletApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TicketSalesScriptletApiClientImpl newInstance(y yVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, x xVar, n nVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketSalesScriptletApiClientImpl(yVar, ticketsAndPassesEnvironment, xVar, nVar, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesScriptletApiClientImpl m62get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (x) this.timeProvider.get(), (n) this.parkAppConfigurationProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
