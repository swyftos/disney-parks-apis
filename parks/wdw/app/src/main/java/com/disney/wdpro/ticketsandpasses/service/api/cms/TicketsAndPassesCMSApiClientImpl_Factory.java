package com.disney.wdpro.ticketsandpasses.service.api.cms;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class TicketsAndPassesCMSApiClientImpl_Factory implements e<TicketsAndPassesCMSApiClientImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<x> oAuthApiClientProvider;

    private TicketsAndPassesCMSApiClientImpl_Factory(j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static TicketsAndPassesCMSApiClientImpl_Factory create(j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        return new TicketsAndPassesCMSApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static TicketsAndPassesCMSApiClientImpl newInstance(x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketsAndPassesCMSApiClientImpl(xVar, ticketsAndPassesEnvironment, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesCMSApiClientImpl m1get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
