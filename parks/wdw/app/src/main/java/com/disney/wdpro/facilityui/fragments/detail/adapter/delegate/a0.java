package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements jm0.e<z> {
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;

    private a0(jm0.j<LiveConfigurations> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        this.liveConfigurationsProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static a0 a(jm0.j<LiveConfigurations> jVar, jm0.j<com.disney.wdpro.commons.utils.l> jVar2) {
        return new a0(jVar, jVar2);
    }

    public static z c(LiveConfigurations liveConfigurations, com.disney.wdpro.commons.utils.l lVar) {
        return new z(liveConfigurations, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z get() {
        return c((LiveConfigurations) this.liveConfigurationsProvider.get(), (com.disney.wdpro.commons.utils.l) this.glueTextUtilProvider.get());
    }
}
