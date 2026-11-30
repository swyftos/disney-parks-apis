package o20;

import com.disney.wdpro.commons.monitor.v;
import com.squareup.otto.Bus;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l implements dl0.e<k> {
    private final dl0.j<Bus> busProvider;
    private final dl0.j<Set<Class<? extends com.disney.wdpro.commons.d>>> excludedClassSetProvider;
    private final dl0.j<v> reachabilityMonitorProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.a> reachabilityTrackerProvider;

    private l(dl0.j<Bus> jVar, dl0.j<v> jVar2, dl0.j<com.disney.wdpro.commons.monitor.a> jVar3, dl0.j<Set<Class<? extends com.disney.wdpro.commons.d>>> jVar4) {
        this.busProvider = jVar;
        this.reachabilityMonitorProvider = jVar2;
        this.reachabilityTrackerProvider = jVar3;
        this.excludedClassSetProvider = jVar4;
    }

    public static l a(dl0.j<Bus> jVar, dl0.j<v> jVar2, dl0.j<com.disney.wdpro.commons.monitor.a> jVar3, dl0.j<Set<Class<? extends com.disney.wdpro.commons.d>>> jVar4) {
        return new l(jVar, jVar2, jVar3, jVar4);
    }

    public static k c(Bus bus, v vVar, com.disney.wdpro.commons.monitor.a aVar, Set<Class<? extends com.disney.wdpro.commons.d>> set) {
        return new k(bus, vVar, aVar, set);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Bus) this.busProvider.get(), (v) this.reachabilityMonitorProvider.get(), (com.disney.wdpro.commons.monitor.a) this.reachabilityTrackerProvider.get(), (Set) this.excludedClassSetProvider.get());
    }
}
