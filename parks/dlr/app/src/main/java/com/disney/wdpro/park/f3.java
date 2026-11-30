package com.disney.wdpro.park;

import com.disney.wdpro.commons.monitor.FakeLocationManager;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f3 implements tk0.e<com.disney.wdpro.commons.monitor.l> {
    private final tk0.j<FakeLocationManager> fakeLocationManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.i> locationManagerMonitorProvider;
    private final n1 module;
    private final tk0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private f3(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<com.disney.wdpro.commons.monitor.i> jVar2, tk0.j<FakeLocationManager> jVar3) {
        this.module = n1Var;
        this.secretConfigProvider = jVar;
        this.locationManagerMonitorProvider = jVar2;
        this.fakeLocationManagerProvider = jVar3;
    }

    public static f3 a(n1 n1Var, tk0.j<com.disney.wdpro.park.settings.u> jVar, tk0.j<com.disney.wdpro.commons.monitor.i> jVar2, tk0.j<FakeLocationManager> jVar3) {
        return new f3(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.monitor.l c(n1 n1Var, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.monitor.i iVar, FakeLocationManager fakeLocationManager) {
        return (com.disney.wdpro.commons.monitor.l) tk0.i.e(n1Var.q0(uVar, iVar, fakeLocationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.monitor.l get() {
        return c(this.module, (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.monitor.i) this.locationManagerMonitorProvider.get(), (FakeLocationManager) this.fakeLocationManagerProvider.get());
    }
}
