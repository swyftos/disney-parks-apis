package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.provider.j;
import tk0.e;
import tk0.i;
import z70.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class z implements e<j> {
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<b> mapFeatureToggleProvider;
    private final w module;

    private z(w wVar, tk0.j<b> jVar, tk0.j<LiveConfigurations> jVar2) {
        this.module = wVar;
        this.mapFeatureToggleProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
    }

    public static z a(w wVar, tk0.j<b> jVar, tk0.j<LiveConfigurations> jVar2) {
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
