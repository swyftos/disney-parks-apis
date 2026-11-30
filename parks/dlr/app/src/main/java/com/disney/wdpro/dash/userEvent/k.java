package com.disney.wdpro.dash.userEvent;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements tk0.e<UserEventManagerImpl> {
    private final tk0.j<a> appIdProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final tk0.j<yn.i> experienceRepoProvider;
    private final tk0.j<Context> globalContextProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<DashSecureConfig> privateDbConfigProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<l> userEventTimestampFormatterProvider;

    private k(tk0.j<a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar3, tk0.j<DashSecureConfig> jVar4, tk0.j<com.disney.wdpro.commons.n> jVar5, tk0.j<yn.i> jVar6, tk0.j<Context> jVar7, tk0.j<x> jVar8, tk0.j<com.disney.wdpro.commons.monitor.l> jVar9, tk0.j<l> jVar10) {
        this.appIdProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.dbManagerProvider = jVar3;
        this.privateDbConfigProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
        this.experienceRepoProvider = jVar6;
        this.globalContextProvider = jVar7;
        this.timeProvider = jVar8;
        this.locationMonitorProvider = jVar9;
        this.userEventTimestampFormatterProvider = jVar10;
    }

    public static k a(tk0.j<a> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar3, tk0.j<DashSecureConfig> jVar4, tk0.j<com.disney.wdpro.commons.n> jVar5, tk0.j<yn.i> jVar6, tk0.j<Context> jVar7, tk0.j<x> jVar8, tk0.j<com.disney.wdpro.commons.monitor.l> jVar9, tk0.j<l> jVar10) {
        return new k(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static UserEventManagerImpl c(a aVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.dash.couchbase.m mVar, DashSecureConfig dashSecureConfig, com.disney.wdpro.commons.n nVar, yn.i iVar, Context context, x xVar, com.disney.wdpro.commons.monitor.l lVar, l lVar2) {
        return new UserEventManagerImpl(aVar, fVar, mVar, dashSecureConfig, nVar, iVar, context, xVar, lVar, lVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserEventManagerImpl get() {
        return c((a) this.appIdProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (DashSecureConfig) this.privateDbConfigProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (yn.i) this.experienceRepoProvider.get(), (Context) this.globalContextProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (l) this.userEventTimestampFormatterProvider.get());
    }
}
