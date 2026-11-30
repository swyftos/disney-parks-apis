package com.disney.wdpro.commons.monitor;

import android.content.Context;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements dl0.e<a> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Bus> busProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l> locationMonitorProvider;
    private final dl0.j<v> reachabilityMonitorProvider;

    private c(dl0.j<Context> jVar, dl0.j<Bus> jVar2, dl0.j<v> jVar3, dl0.j<l> jVar4, dl0.j<qm.j> jVar5) {
        this.contextProvider = jVar;
        this.busProvider = jVar2;
        this.reachabilityMonitorProvider = jVar3;
        this.locationMonitorProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
    }

    public static c a(dl0.j<Context> jVar, dl0.j<Bus> jVar2, dl0.j<v> jVar3, dl0.j<l> jVar4, dl0.j<qm.j> jVar5) {
        return new c(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(Context context, Bus bus, v vVar, l lVar, qm.j jVar) {
        return new a(context, bus, vVar, lVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (Bus) this.busProvider.get(), (v) this.reachabilityMonitorProvider.get(), (l) this.locationMonitorProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
