package com.disney.wdpro.dash.couchbase;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.httpclient.authentication.f;
import java.util.UUID;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class u implements e<t> {
    private final j<k> analyticsHelperProvider;
    private final j<UUID> appSessionIDProvider;
    private final j<f> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<w> finderDatabaseProvider;
    private final j<l> locationMonitorProvider;
    private final j<r> mapConfigurationProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<com.disney.wdpro.park.monitor.j> speedTrackerProvider;

    private u(j<n> jVar, j<k> jVar2, j<o> jVar3, j<Context> jVar4, j<f> jVar5, j<com.disney.wdpro.park.monitor.j> jVar6, j<l> jVar7, j<r> jVar8, j<UUID> jVar9, j<w> jVar10) {
        this.parkAppConfigurationProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.contextProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.speedTrackerProvider = jVar6;
        this.locationMonitorProvider = jVar7;
        this.mapConfigurationProvider = jVar8;
        this.appSessionIDProvider = jVar9;
        this.finderDatabaseProvider = jVar10;
    }

    public static u a(j<n> jVar, j<k> jVar2, j<o> jVar3, j<Context> jVar4, j<f> jVar5, j<com.disney.wdpro.park.monitor.j> jVar6, j<l> jVar7, j<r> jVar8, j<UUID> jVar9, j<w> jVar10) {
        return new u(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static t c(n nVar, k kVar, o oVar, Context context, f fVar, com.disney.wdpro.park.monitor.j jVar, l lVar, r rVar, UUID uuid, w wVar) {
        return new t(nVar, kVar, oVar, context, fVar, jVar, lVar, rVar, uuid, wVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((n) this.parkAppConfigurationProvider.get(), (k) this.analyticsHelperProvider.get(), (o) this.crashHelperProvider.get(), (Context) this.contextProvider.get(), (f) this.authenticationManagerProvider.get(), (com.disney.wdpro.park.monitor.j) this.speedTrackerProvider.get(), (l) this.locationMonitorProvider.get(), (r) this.mapConfigurationProvider.get(), (UUID) this.appSessionIDProvider.get(), (w) this.finderDatabaseProvider.get());
    }
}
