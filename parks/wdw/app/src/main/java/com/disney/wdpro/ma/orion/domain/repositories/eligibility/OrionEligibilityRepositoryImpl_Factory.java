package com.disney.wdpro.ma.orion.domain.repositories.eligibility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionEligibilityRepositoryImpl_Factory implements e<OrionEligibilityRepositoryImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<DisneyLocationRegionsMonitor> locationMonitorProvider;

    private OrionEligibilityRepositoryImpl_Factory(j<OrionVASEaApiClient> jVar, j<AuthenticationManager> jVar2, j<o> jVar3, j<DisneyLocationRegionsMonitor> jVar4) {
        this.apiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.locationMonitorProvider = jVar4;
    }

    public static OrionEligibilityRepositoryImpl_Factory create(j<OrionVASEaApiClient> jVar, j<AuthenticationManager> jVar2, j<o> jVar3, j<DisneyLocationRegionsMonitor> jVar4) {
        return new OrionEligibilityRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionEligibilityRepositoryImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, AuthenticationManager authenticationManager, o oVar, DisneyLocationRegionsMonitor disneyLocationRegionsMonitor) {
        return new OrionEligibilityRepositoryImpl(orionVASEaApiClient, authenticationManager, oVar, disneyLocationRegionsMonitor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibilityRepositoryImpl m27get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (o) this.crashHelperProvider.get(), (DisneyLocationRegionsMonitor) this.locationMonitorProvider.get());
    }
}
