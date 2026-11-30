package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.provider.j;
import jm0.e;
import jm0.i;
import z80.b;

/* JADX INFO: loaded from: classes22.dex */
public final class z implements e<j> {
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<b> mapFeatureToggleProvider;
    private final w module;

    private z(w wVar, jm0.j<b> jVar, jm0.j<LiveConfigurations> jVar2) {
        this.module = wVar;
        this.mapFeatureToggleProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
    }

    public static z a(w wVar, jm0.j<b> jVar, jm0.j<LiveConfigurations> jVar2) {
        return new z(wVar, jVar, jVar2);
    }

    public static j c(w wVar, b bVar, LiveConfigurations liveConfigurations) {
        return (j) i.e(wVar.c(bVar, liveConfigurations));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c(this.module, (b) this.mapFeatureToggleProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
