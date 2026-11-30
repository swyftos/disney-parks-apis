package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class f implements tk0.e<e> {
    private final tk0.j<yn.b> blockoutsRepositoryProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private f(tk0.j<yn.b> jVar, tk0.j<LiveConfigurations> jVar2) {
        this.blockoutsRepositoryProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
    }

    public static f a(tk0.j<yn.b> jVar, tk0.j<LiveConfigurations> jVar2) {
        return new f(jVar, jVar2);
    }

    public static e c(yn.b bVar, LiveConfigurations liveConfigurations) {
        return new e(bVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((yn.b) this.blockoutsRepositoryProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
