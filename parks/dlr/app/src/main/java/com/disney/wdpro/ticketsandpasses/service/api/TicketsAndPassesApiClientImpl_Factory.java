package com.disney.wdpro.ticketsandpasses.service.api;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;
import com.disney.wdpro.ticketsandpasses.service.util.TnPClientServicesNewRelicCrashHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesApiClientImpl_Factory implements e<TicketsAndPassesApiClientImpl> {
    private final j<BulkHttpApiClient> bulkHttpApiClientProvider;
    private final j<TnPClientServicesNewRelicCrashHelper> crashHelperProvider;
    private final j<TicketsAndPassesEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private TicketsAndPassesApiClientImpl_Factory(j<y> jVar, j<BulkHttpApiClient> jVar2, j<TicketsAndPassesEnvironment> jVar3, j<TnPClientServicesNewRelicCrashHelper> jVar4, j<RemoteConfiguration> jVar5) {
        this.oAuthApiClientProvider = jVar;
        this.bulkHttpApiClientProvider = jVar2;
        this.environmentProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
    }

    public static TicketsAndPassesApiClientImpl_Factory create(j<y> jVar, j<BulkHttpApiClient> jVar2, j<TicketsAndPassesEnvironment> jVar3, j<TnPClientServicesNewRelicCrashHelper> jVar4, j<RemoteConfiguration> jVar5) {
        return new TicketsAndPassesApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static TicketsAndPassesApiClientImpl newInstance(y yVar, BulkHttpApiClient bulkHttpApiClient, TicketsAndPassesEnvironment ticketsAndPassesEnvironment, TnPClientServicesNewRelicCrashHelper tnPClientServicesNewRelicCrashHelper, RemoteConfiguration remoteConfiguration) {
        return new TicketsAndPassesApiClientImpl(yVar, bulkHttpApiClient, ticketsAndPassesEnvironment, tnPClientServicesNewRelicCrashHelper, remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketsAndPassesApiClientImpl m58get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (BulkHttpApiClient) this.bulkHttpApiClientProvider.get(), (TicketsAndPassesEnvironment) this.environmentProvider.get(), (TnPClientServicesNewRelicCrashHelper) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
