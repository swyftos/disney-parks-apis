package com.disney.wdpro.park.monitor;

import com.disney.wdpro.commons.monitor.v;
import com.squareup.otto.Bus;
import java.util.Set;

/* JADX INFO: loaded from: classes22.dex */
public final class o implements jm0.e<n> {
    private final jm0.j<Bus> busProvider;
    private final jm0.j<Set<Class<? extends com.disney.wdpro.commons.d>>> excludedClassSetProvider;
    private final jm0.j<v> reachabilityMonitorProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.a> reachabilityTrackerProvider;

    private o(jm0.j<Bus> jVar, jm0.j<v> jVar2, jm0.j<com.disney.wdpro.commons.monitor.a> jVar3, jm0.j<Set<Class<? extends com.disney.wdpro.commons.d>>> jVar4) {
        this.busProvider = jVar;
        this.reachabilityMonitorProvider = jVar2;
        this.reachabilityTrackerProvider = jVar3;
        this.excludedClassSetProvider = jVar4;
    }

    public static o a(jm0.j<Bus> jVar, jm0.j<v> jVar2, jm0.j<com.disney.wdpro.commons.monitor.a> jVar3, jm0.j<Set<Class<? extends com.disney.wdpro.commons.d>>> jVar4) {
        return new o(jVar, jVar2, jVar3, jVar4);
    }

    public static n c(Bus bus, v vVar, com.disney.wdpro.commons.monitor.a aVar, Set<Class<? extends com.disney.wdpro.commons.d>> set) {
        return new n(bus, vVar, aVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Bus) this.busProvider.get(), (v) this.reachabilityMonitorProvider.get(), (com.disney.wdpro.commons.monitor.a) this.reachabilityTrackerProvider.get(), (Set) this.excludedClassSetProvider.get());
    }
}
