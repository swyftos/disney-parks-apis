package com.disney.wdpro.dlr.di;

import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class k6 implements tk0.e<DisneyLocationEventHandler> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<LocationServicesEventHandler> locationServicesHandlerProvider;
    private final j6 module;

    private k6(j6 j6Var, tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<LocationServicesEventHandler> jVar3) {
        this.module = j6Var;
        this.locationMonitorProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.locationServicesHandlerProvider = jVar3;
    }

    public static k6 a(j6 j6Var, tk0.j<com.disney.wdpro.commons.monitor.l> jVar, tk0.j<com.disney.wdpro.analytics.o> jVar2, tk0.j<LocationServicesEventHandler> jVar3) {
        return new k6(j6Var, jVar, jVar2, jVar3);
    }

    public static DisneyLocationEventHandler c(j6 j6Var, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.analytics.o oVar, LocationServicesEventHandler locationServicesEventHandler) {
        return (DisneyLocationEventHandler) tk0.i.e(j6Var.a(lVar, oVar, locationServicesEventHandler));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DisneyLocationEventHandler get() {
        return c(this.module, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (LocationServicesEventHandler) this.locationServicesHandlerProvider.get());
    }
}
