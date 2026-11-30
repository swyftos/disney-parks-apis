package com.disney.wdpro.ticketsandpasses.service.api.lexvas;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class LexvasApiClientImpl_Factory implements e<LexvasApiClientImpl> {
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<x> oAuthApiClientProvider;
    private final j<com.disney.wdpro.commons.x> timeProvider;

    private LexvasApiClientImpl_Factory(j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<TnPClientServicesNewRelicCrashHelper> jVar4) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.timeProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static LexvasApiClientImpl_Factory create(j<x> jVar, j<TicketsAndPassesEnvironment> jVar2, j<com.disney.wdpro.commons.x> jVar3, j<TnPClientServicesNewRelicCrashHelper> jVar4) {
        return new LexvasApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LexvasApiClientImpl newInstance(x xVar, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, com.disney.wdpro.commons.x xVar2, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper) {
        return new LexvasApiClientImpl(xVar, ticketsAndPassesEnvironment, xVar2, tnPClientServicesNewRelicCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LexvasApiClientImpl m2get() {
        return newInstance((x) this.oAuthApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get());
    }
}
