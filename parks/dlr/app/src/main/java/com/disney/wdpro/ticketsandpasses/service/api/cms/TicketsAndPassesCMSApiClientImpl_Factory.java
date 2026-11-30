package com.disney.wdpro.ticketsandpasses.service.api.cms;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesCMSApiClientImpl_Factory implements e<TicketsAndPassesCMSApiClientImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;

    private TicketsAndPassesCMSApiClientImpl_Factory(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static TicketsAndPassesCMSApiClientImpl_Factory create(j<y> jVar, j<TicketsAndPassesEnvironment> jVar2, j<TnPClientServicesNewRelicCrashHelper> jVar3) {
        return new TicketsAndPassesCMSApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static TicketsAndPassesCMSApiClientImpl newInstance(y yVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new TicketsAndPassesCMSApiClientImpl(yVar, ticketsAndPassesEnvironment, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesCMSApiClientImpl m59get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
