package com.disney.wdpro.park.helpers;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.c7;

/* JADX INFO: loaded from: classes22.dex */
public final class i implements jm0.e<h> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.g> dashboardRepositoryProvider;
    private final jm0.j<com.disney.wdpro.park.data.api.a> healthCheckApiClientProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;
    private final jm0.j<com.google.common.base.p<c7>> resortProvider;

    private i(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.monitor.l> jVar2, jm0.j<com.disney.wdpro.commons.k> jVar3, jm0.j<oo.g> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<com.google.common.base.p<c7>> jVar6, jm0.j<com.disney.wdpro.park.data.api.a> jVar7) {
        this.contextProvider = jVar;
        this.locationMonitorProvider = jVar2;
        this.mapConfigurationProvider = jVar3;
        this.dashboardRepositoryProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.resortProvider = jVar6;
        this.healthCheckApiClientProvider = jVar7;
    }

    public static i a(jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.monitor.l> jVar2, jm0.j<com.disney.wdpro.commons.k> jVar3, jm0.j<oo.g> jVar4, jm0.j<AuthenticationManager> jVar5, jm0.j<com.google.common.base.p<c7>> jVar6, jm0.j<com.disney.wdpro.park.data.api.a> jVar7) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static h c(Context context, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, oo.g gVar, AuthenticationManager authenticationManager, com.google.common.base.p<c7> pVar, com.disney.wdpro.park.data.api.a aVar) {
        return new h(context, lVar, kVar, gVar, authenticationManager, pVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get(), (oo.g) this.dashboardRepositoryProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.google.common.base.p) this.resortProvider.get(), (com.disney.wdpro.park.data.api.a) this.healthCheckApiClientProvider.get());
    }
}
