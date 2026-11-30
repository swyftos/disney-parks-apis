package com.disney.wdpro.dash.userEvent;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes35.dex */
public final class k implements jm0.e<UserEventManagerImpl> {
    private final jm0.j<a> appIdProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<oo.j> experienceRepoProvider;
    private final jm0.j<Context> globalContextProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<DashSecureConfig> privateDbConfigProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<l> userEventTimestampFormatterProvider;

    private k(jm0.j<a> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar3, jm0.j<DashSecureConfig> jVar4, jm0.j<com.disney.wdpro.commons.n> jVar5, jm0.j<oo.j> jVar6, jm0.j<Context> jVar7, jm0.j<x> jVar8, jm0.j<com.disney.wdpro.commons.monitor.l> jVar9, jm0.j<l> jVar10) {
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

    public static k a(jm0.j<a> jVar, jm0.j<AuthenticationManager> jVar2, jm0.j<com.disney.wdpro.dash.couchbase.m> jVar3, jm0.j<DashSecureConfig> jVar4, jm0.j<com.disney.wdpro.commons.n> jVar5, jm0.j<oo.j> jVar6, jm0.j<Context> jVar7, jm0.j<x> jVar8, jm0.j<com.disney.wdpro.commons.monitor.l> jVar9, jm0.j<l> jVar10) {
        return new k(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static UserEventManagerImpl c(a aVar, AuthenticationManager authenticationManager, com.disney.wdpro.dash.couchbase.m mVar, DashSecureConfig dashSecureConfig, com.disney.wdpro.commons.n nVar, oo.j jVar, Context context, x xVar, com.disney.wdpro.commons.monitor.l lVar, l lVar2) {
        return new UserEventManagerImpl(aVar, authenticationManager, mVar, dashSecureConfig, nVar, jVar, context, xVar, lVar, lVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserEventManagerImpl get() {
        return c((a) this.appIdProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get(), (DashSecureConfig) this.privateDbConfigProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (oo.j) this.experienceRepoProvider.get(), (Context) this.globalContextProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (l) this.userEventTimestampFormatterProvider.get());
    }
}
