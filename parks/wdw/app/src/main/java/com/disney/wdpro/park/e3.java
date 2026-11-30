package com.disney.wdpro.park;

import com.disney.wdpro.commons.monitor.FakeLocationManager;

/* JADX INFO: loaded from: classes22.dex */
public final class e3 implements jm0.e<com.disney.wdpro.commons.monitor.l> {
    private final jm0.j<FakeLocationManager> fakeLocationManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.monitor.i> locationManagerMonitorProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private e3(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.commons.monitor.i> jVar2, jm0.j<FakeLocationManager> jVar3) {
        this.module = n1Var;
        this.secretConfigProvider = jVar;
        this.locationManagerMonitorProvider = jVar2;
        this.fakeLocationManagerProvider = jVar3;
    }

    public static e3 a(n1 n1Var, jm0.j<com.disney.wdpro.park.settings.u> jVar, jm0.j<com.disney.wdpro.commons.monitor.i> jVar2, jm0.j<FakeLocationManager> jVar3) {
        return new e3(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.monitor.l c(n1 n1Var, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.monitor.i iVar, FakeLocationManager fakeLocationManager) {
        return (com.disney.wdpro.commons.monitor.l) jm0.i.e(n1Var.p0(uVar, iVar, fakeLocationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.monitor.l get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.monitor.i) this.locationManagerMonitorProvider.get(), (FakeLocationManager) this.fakeLocationManagerProvider.get());
    }
}
