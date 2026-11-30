package com.disney.wdpro.park.dashboard.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.k;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.park.analytics.i;
import com.disney.wdpro.park.settings.u;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f implements tk0.e<e> {
    private final j<i> appInstanceIdProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<com.disney.wdpro.commons.utils.e> commonsLocationUtilsProvider;
    private final j<o> crashHelperProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<l> locationMonitorProvider;
    private final j<k> mapConfigurationProvider;
    private final j<u> parkLibSecretConfigProvider;
    private final j<v> reachabilityMonitorProvider;

    private f(j<o> jVar, j<i> jVar2, j<v> jVar3, j<LiveConfigurations> jVar4, j<com.disney.wdpro.httpclient.authentication.f> jVar5, j<u> jVar6, j<l> jVar7, j<k> jVar8, j<com.disney.wdpro.commons.utils.e> jVar9) {
        this.crashHelperProvider = jVar;
        this.appInstanceIdProvider = jVar2;
        this.reachabilityMonitorProvider = jVar3;
        this.liveConfigurationsProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.parkLibSecretConfigProvider = jVar6;
        this.locationMonitorProvider = jVar7;
        this.mapConfigurationProvider = jVar8;
        this.commonsLocationUtilsProvider = jVar9;
    }

    public static f a(j<o> jVar, j<i> jVar2, j<v> jVar3, j<LiveConfigurations> jVar4, j<com.disney.wdpro.httpclient.authentication.f> jVar5, j<u> jVar6, j<l> jVar7, j<k> jVar8, j<com.disney.wdpro.commons.utils.e> jVar9) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static e c(o oVar, i iVar, v vVar, LiveConfigurations liveConfigurations, com.disney.wdpro.httpclient.authentication.f fVar, u uVar, l lVar, k kVar, com.disney.wdpro.commons.utils.e eVar) {
        return new e(oVar, iVar, vVar, liveConfigurations, fVar, uVar, lVar, kVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((o) this.crashHelperProvider.get(), (i) this.appInstanceIdProvider.get(), (v) this.reachabilityMonitorProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (l) this.locationMonitorProvider.get(), (k) this.mapConfigurationProvider.get(), (com.disney.wdpro.commons.utils.e) this.commonsLocationUtilsProvider.get());
    }
}
