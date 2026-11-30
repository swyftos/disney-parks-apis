package com.disney.wdpro.facilityui.business;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<d> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;

    private e(jm0.j<Context> jVar, jm0.j<LiveConfigurations> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        this.contextProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static e a(jm0.j<Context> jVar, jm0.j<LiveConfigurations> jVar2, jm0.j<com.disney.wdpro.commons.utils.l> jVar3) {
        return new e(jVar, jVar2, jVar3);
    }

    public static d c(Context context, LiveConfigurations liveConfigurations) {
        return new d(context, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        d dVarC = c((Context) this.contextProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
        f.a(dVarC, (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
        return dVarC;
    }
}
