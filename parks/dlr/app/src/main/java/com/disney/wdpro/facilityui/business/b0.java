package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b0 implements tk0.e<a0> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private b0(tk0.j<Context> jVar, tk0.j<LiveConfigurations> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static b0 a(tk0.j<Context> jVar, tk0.j<LiveConfigurations> jVar2, tk0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new b0(jVar, jVar2, jVar3);
    }

    public static a0 c(Context context, LiveConfigurations liveConfigurations) {
        return new a0(context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a0 get() {
        a0 a0VarC = c((Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
        c0.a(a0VarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return a0VarC;
    }
}
