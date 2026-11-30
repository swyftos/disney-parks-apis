package com.disney.wdpro.park.analytics;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import q80.a0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<o20.a> analyticsUserSettingsCacheProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<a0> permissionsUtilProvider;

    private g(dl0.j<LiveConfigurations> jVar, dl0.j<Context> jVar2, dl0.j<qm.j> jVar3, dl0.j<o20.a> jVar4, dl0.j<a0> jVar5) {
        this.liveConfigurationsProvider = jVar;
        this.contextProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.analyticsUserSettingsCacheProvider = jVar4;
        this.permissionsUtilProvider = jVar5;
    }

    public static g a(dl0.j<LiveConfigurations> jVar, dl0.j<Context> jVar2, dl0.j<qm.j> jVar3, dl0.j<o20.a> jVar4, dl0.j<a0> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(LiveConfigurations liveConfigurations, Context context) {
        return new f(liveConfigurations, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        f fVarC = c((LiveConfigurations) this.liveConfigurationsProvider.get(), (Context) this.contextProvider.get());
        h.a(fVarC, (qm.j) this.analyticsHelperProvider.get());
        h.b(fVarC, (o20.a) this.analyticsUserSettingsCacheProvider.get());
        h.c(fVarC, (a0) this.permissionsUtilProvider.get());
        return fVarC;
    }
}
