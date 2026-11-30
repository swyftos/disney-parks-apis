package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b1 implements tk0.e<a1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.y0> facilityConfigProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private b1(tk0.j<Context> jVar, tk0.j<LiveConfigurations> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4) {
        this.contextProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.facilityConfigProvider = jVar4;
    }

    public static b1 a(tk0.j<Context> jVar, tk0.j<LiveConfigurations> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.y0> jVar4) {
        return new b1(jVar, jVar2, jVar3, jVar4);
    }

    public static a1 c(Context context, LiveConfigurations liveConfigurations, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.facilityui.fragments.y0 y0Var) {
        return new a1(context, liveConfigurations, kVar, y0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a1 get() {
        return c((Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.facilityui.fragments.y0) this.facilityConfigProvider.get());
    }
}
