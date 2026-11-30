package com.disney.wdpro.ticketsandpasses.service.api.scriptlet;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketModsScriptletApiClientImpl_Factory implements e<TicketModsScriptletApiClientImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;

    private TicketModsScriptletApiClientImpl_Factory(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static TicketModsScriptletApiClientImpl_Factory create(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        return new TicketModsScriptletApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static TicketModsScriptletApiClientImpl newInstance(y yVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketModsScriptletApiClientImpl(yVar, ticketsAndPassesEnvironment, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketModsScriptletApiClientImpl m61get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
