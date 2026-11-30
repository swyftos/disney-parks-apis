package com.disney.wdpro.park.analytics;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.support.permissions.a0;

/* JADX INFO: loaded from: classes22.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.park.monitor.a> analyticsUserSettingsCacheProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<a0> permissionsUtilProvider;

    private g(jm0.j<LiveConfigurations> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.park.monitor.a> jVar4, jm0.j<a0> jVar5) {
        this.liveConfigurationsProvider = jVar;
        this.contextProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.analyticsUserSettingsCacheProvider = jVar4;
        this.permissionsUtilProvider = jVar5;
    }

    public static g a(jm0.j<LiveConfigurations> jVar, jm0.j<Context> jVar2, jm0.j<com.disney.wdpro.analytics.k> jVar3, jm0.j<com.disney.wdpro.park.monitor.a> jVar4, jm0.j<a0> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(LiveConfigurations liveConfigurations, Context context) {
        return new f(liveConfigurations, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        f fVarC = c((LiveConfigurations) this.liveConfigurationsProvider.get(), (Context) this.contextProvider.get());
        h.a(fVarC, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        h.b(fVarC, (com.disney.wdpro.park.monitor.a) this.analyticsUserSettingsCacheProvider.get());
        h.c(fVarC, (a0) this.permissionsUtilProvider.get());
        return fVarC;
    }
}
