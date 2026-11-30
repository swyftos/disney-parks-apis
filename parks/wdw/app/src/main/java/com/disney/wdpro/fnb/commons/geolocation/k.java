package com.disney.wdpro.fnb.commons.geolocation;

import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements im0.b<j> {
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final jm0.j<com.disney.wdpro.fnb.commons.k<p>> viewModelFactoryProvider;

    public static void a(j jVar, com.disney.wdpro.commons.monitor.l lVar) {
        jVar.locationMonitor = lVar;
    }

    public static void b(j jVar, com.disney.wdpro.fnb.commons.k<p> kVar) {
        jVar.viewModelFactory = kVar;
    }
}
