package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;

/* JADX INFO: loaded from: classes32.dex */
public final class c7 implements jm0.e<DisneyLocationEventHandler> {
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<LocationServicesEventHandler> locationServicesHandlerProvider;
    private final b7 module;

    private c7(b7 b7Var, jm0.j<com.disney.wdpro.commons.monitor.l> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<LocationServicesEventHandler> jVar3) {
        this.module = b7Var;
        this.locationMonitorProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.locationServicesHandlerProvider = jVar3;
    }

    public static c7 a(b7 b7Var, jm0.j<com.disney.wdpro.commons.monitor.l> jVar, jm0.j<com.disney.wdpro.analytics.o> jVar2, jm0.j<LocationServicesEventHandler> jVar3) {
        return new c7(b7Var, jVar, jVar2, jVar3);
    }

    public static DisneyLocationEventHandler c(b7 b7Var, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.analytics.o oVar, LocationServicesEventHandler locationServicesEventHandler) {
        return (DisneyLocationEventHandler) jm0.i.e(b7Var.a(lVar, oVar, locationServicesEventHandler));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DisneyLocationEventHandler get() {
        return c(this.module, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (LocationServicesEventHandler) this.locationServicesHandlerProvider.get());
    }
}
