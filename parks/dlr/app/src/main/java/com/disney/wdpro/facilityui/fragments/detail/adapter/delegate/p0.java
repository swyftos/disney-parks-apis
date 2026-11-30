package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class p0 implements tk0.e<o0> {
    private final tk0.j<ao.c> analyticsTrackerProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private p0(tk0.j<Context> jVar, tk0.j<ao.c> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        this.contextProvider = jVar;
        this.analyticsTrackerProvider = jVar2;
        this.liveConfigurationsProvider = jVar3;
        this.glueTextUtilProvider = jVar4;
    }

    public static p0 a(tk0.j<Context> jVar, tk0.j<ao.c> jVar2, tk0.j<LiveConfigurations> jVar3, tk0.j<com.disney.wdpro.commons.utils.l> jVar4) {
        return new p0(jVar, jVar2, jVar3, jVar4);
    }

    public static o0 c(Context context, ao.c cVar, LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar) {
        return new o0(context, cVar, liveConfigurations, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o0 get() {
        return c((Context) this.contextProvider.get(), (ao.c) this.analyticsTrackerProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
