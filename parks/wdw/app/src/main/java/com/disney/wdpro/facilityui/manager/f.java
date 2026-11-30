package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<e> {
    private final jm0.j<oo.b> blockoutsRepositoryProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;

    private f(jm0.j<oo.b> jVar, jm0.j<LiveConfigurations> jVar2) {
        this.blockoutsRepositoryProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
    }

    public static f a(jm0.j<oo.b> jVar, jm0.j<LiveConfigurations> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(oo.b bVar, LiveConfigurations liveConfigurations) {
        return new e(bVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((oo.b) this.blockoutsRepositoryProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
