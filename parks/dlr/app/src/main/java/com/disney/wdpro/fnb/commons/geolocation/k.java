package com.disney.wdpro.fnb.commons.geolocation;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class k implements sk0.b<j> {
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<p>> viewModelFactoryProvider;

    public static void a(j jVar, com.disney.wdpro.commons.monitor.l lVar) {
        jVar.locationMonitor = lVar;
    }

    public static void b(j jVar, com.disney.wdpro.fnb.commons.k<p> kVar) {
        jVar.viewModelFactory = kVar;
    }
}
