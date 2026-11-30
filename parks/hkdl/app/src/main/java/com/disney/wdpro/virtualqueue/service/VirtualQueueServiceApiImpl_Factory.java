package com.disney.wdpro.virtualqueue.service;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.model.VirtualQueueEnvironment;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VirtualQueueServiceApiImpl_Factory implements e<VirtualQueueServiceApiImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<VirtualQueueEnvironment> environmentProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<VirtualQueueRegions> vqRegionsProvider;
    private final j<VirtualQueueThemer> vqThemerProvider;

    private VirtualQueueServiceApiImpl_Factory(j<y> jVar, j<VirtualQueueEnvironment> jVar2, j<SharedPreferences> jVar3, j<VirtualQueueRegions> jVar4, j<n> jVar5, j<VirtualQueueThemer> jVar6, j<AuthenticationManager> jVar7) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.sharedPreferencesProvider = jVar3;
        this.vqRegionsProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
        this.vqThemerProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
    }

    public static VirtualQueueServiceApiImpl_Factory create(j<y> jVar, j<VirtualQueueEnvironment> jVar2, j<SharedPreferences> jVar3, j<VirtualQueueRegions> jVar4, j<n> jVar5, j<VirtualQueueThemer> jVar6, j<AuthenticationManager> jVar7) {
        return new VirtualQueueServiceApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static VirtualQueueServiceApiImpl newInstance(y yVar, VirtualQueueEnvironment virtualQueueEnvironment, SharedPreferences sharedPreferences, VirtualQueueRegions virtualQueueRegions, n nVar, VirtualQueueThemer virtualQueueThemer, AuthenticationManager authenticationManager) {
        return new VirtualQueueServiceApiImpl(yVar, virtualQueueEnvironment, sharedPreferences, virtualQueueRegions, nVar, virtualQueueThemer, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VirtualQueueServiceApiImpl m241get() {
        return newInstance((y) this.oAuthApiClientProvider.get(), (VirtualQueueEnvironment) this.environmentProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (VirtualQueueRegions) this.vqRegionsProvider.get(), (n) this.parkAppConfigurationProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
