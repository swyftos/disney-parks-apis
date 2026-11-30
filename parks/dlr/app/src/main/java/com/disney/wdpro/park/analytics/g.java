package com.disney.wdpro.park.analytics;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.support.permissions.a0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.a> analyticsUserSettingsCacheProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<a0> permissionsUtilProvider;

    private g(tk0.j<LiveConfigurations> jVar, tk0.j<Context> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.park.monitor.a> jVar4, tk0.j<a0> jVar5) {
        this.liveConfigurationsProvider = jVar;
        this.contextProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.analyticsUserSettingsCacheProvider = jVar4;
        this.permissionsUtilProvider = jVar5;
    }

    public static g a(tk0.j<LiveConfigurations> jVar, tk0.j<Context> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.park.monitor.a> jVar4, tk0.j<a0> jVar5) {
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
