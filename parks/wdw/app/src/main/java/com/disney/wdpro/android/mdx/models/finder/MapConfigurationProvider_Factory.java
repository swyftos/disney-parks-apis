package com.disney.wdpro.android.mdx.models.finder;

import com.disney.wdpro.commons.config.LiveConfigurations;
import im0.a;
import jm0.d;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class MapConfigurationProvider_Factory implements e<MapConfigurationProvider> {
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<com.disney.wdpro.park.monitor.j> speedMonitorProvider;

    private MapConfigurationProvider_Factory(j<com.disney.wdpro.park.monitor.j> jVar, j<LiveConfigurations> jVar2) {
        this.speedMonitorProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
    }

    public static MapConfigurationProvider_Factory create(j<com.disney.wdpro.park.monitor.j> jVar, j<LiveConfigurations> jVar2) {
        return new MapConfigurationProvider_Factory(jVar, jVar2);
    }

    public static MapConfigurationProvider newInstance(a<com.disney.wdpro.park.monitor.j> aVar, LiveConfigurations liveConfigurations) {
        return new MapConfigurationProvider(aVar, liveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MapConfigurationProvider m1get() {
        return newInstance(d.c(this.speedMonitorProvider), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
