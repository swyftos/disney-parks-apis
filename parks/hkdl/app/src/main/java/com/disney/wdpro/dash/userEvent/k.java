package com.disney.wdpro.dash.userEvent;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<UserEventManagerImpl> {
    private final dl0.j<a> appIdProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<ln0.m> dbManagerProvider;
    private final dl0.j<js.j> experienceRepoProvider;
    private final dl0.j<Context> globalContextProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<DashSecureConfig> privateDbConfigProvider;
    private final dl0.j<x> timeProvider;
    private final dl0.j<l> userEventTimestampFormatterProvider;

    private k(dl0.j<a> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<ln0.m> jVar3, dl0.j<DashSecureConfig> jVar4, dl0.j<com.disney.wdpro.commons.n> jVar5, dl0.j<js.j> jVar6, dl0.j<Context> jVar7, dl0.j<x> jVar8, dl0.j<com.disney.wdpro.commons.monitor.l> jVar9, dl0.j<l> jVar10) {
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

    public static k a(dl0.j<a> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<ln0.m> jVar3, dl0.j<DashSecureConfig> jVar4, dl0.j<com.disney.wdpro.commons.n> jVar5, dl0.j<js.j> jVar6, dl0.j<Context> jVar7, dl0.j<x> jVar8, dl0.j<com.disney.wdpro.commons.monitor.l> jVar9, dl0.j<l> jVar10) {
        return new k(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static UserEventManagerImpl c(a aVar, AuthenticationManager authenticationManager, ln0.m mVar, DashSecureConfig dashSecureConfig, com.disney.wdpro.commons.n nVar, js.j jVar, Context context, x xVar, com.disney.wdpro.commons.monitor.l lVar, l lVar2) {
        return new UserEventManagerImpl(aVar, authenticationManager, mVar, dashSecureConfig, nVar, jVar, context, xVar, lVar, lVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UserEventManagerImpl get() {
        return c((a) this.appIdProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ln0.m) this.dbManagerProvider.get(), (DashSecureConfig) this.privateDbConfigProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (js.j) this.experienceRepoProvider.get(), (Context) this.globalContextProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (l) this.userEventTimestampFormatterProvider.get());
    }
}
