package com.disney.wdpro.park.helpers;

import android.content.Context;
import com.disney.wdpro.park.d7;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class i implements tk0.e<h> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<yn.f> dashboardRepositoryProvider;
    private final tk0.j<com.disney.wdpro.park.data.api.a> healthCheckApiClientProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.commons.k> mapConfigurationProvider;
    private final tk0.j<com.google.common.base.p<d7>> resortProvider;

    private i(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.monitor.l> jVar2, tk0.j<com.disney.wdpro.commons.k> jVar3, tk0.j<yn.f> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<com.google.common.base.p<d7>> jVar6, tk0.j<com.disney.wdpro.park.data.api.a> jVar7) {
        this.contextProvider = jVar;
        this.locationMonitorProvider = jVar2;
        this.mapConfigurationProvider = jVar3;
        this.dashboardRepositoryProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.resortProvider = jVar6;
        this.healthCheckApiClientProvider = jVar7;
    }

    public static i a(tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.monitor.l> jVar2, tk0.j<com.disney.wdpro.commons.k> jVar3, tk0.j<yn.f> jVar4, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar5, tk0.j<com.google.common.base.p<d7>> jVar6, tk0.j<com.disney.wdpro.park.data.api.a> jVar7) {
        return new i(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static h c(Context context, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, yn.f fVar, com.disney.wdpro.httpclient.authentication.f fVar2, com.google.common.base.p<d7> pVar, com.disney.wdpro.park.data.api.a aVar) {
        return new h(context, lVar, kVar, fVar, fVar2, pVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.commons.k) this.mapConfigurationProvider.get(), (yn.f) this.dashboardRepositoryProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.google.common.base.p) this.resortProvider.get(), (com.disney.wdpro.park.data.api.a) this.healthCheckApiClientProvider.get());
    }
}
