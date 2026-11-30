package com.disney.wdpro.ticketsandpasses.service.api.tms;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesTmsApiClientImpl_Factory implements e<TicketsAndPassesTmsApiClientImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<x> timeProvider;

    private TicketsAndPassesTmsApiClientImpl_Factory(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<x> jVar3, j<TnPClientServicesNewRelicCrashHelper> jVar4) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.timeProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static TicketsAndPassesTmsApiClientImpl_Factory create(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<x> jVar3, j<TnPClientServicesNewRelicCrashHelper> jVar4) {
        return new TicketsAndPassesTmsApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static TicketsAndPassesTmsApiClientImpl newInstance(y yVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, x xVar, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketsAndPassesTmsApiClientImpl(yVar, ticketsAndPassesEnvironment, xVar, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesTmsApiClientImpl m63get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (x) this.timeProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
