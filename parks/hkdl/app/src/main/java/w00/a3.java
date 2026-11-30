package w00;

import com.disney.wdpro.commons.monitor.FakeLocationManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a3 implements dl0.e<com.disney.wdpro.commons.monitor.l> {
    private final dl0.j<FakeLocationManager> fakeLocationManagerProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.i> locationManagerMonitorProvider;
    private final k1 module;
    private final dl0.j<y20.u> secretConfigProvider;

    private a3(k1 k1Var, dl0.j<y20.u> jVar, dl0.j<com.disney.wdpro.commons.monitor.i> jVar2, dl0.j<FakeLocationManager> jVar3) {
        this.module = k1Var;
        this.secretConfigProvider = jVar;
        this.locationManagerMonitorProvider = jVar2;
        this.fakeLocationManagerProvider = jVar3;
    }

    public static a3 a(k1 k1Var, dl0.j<y20.u> jVar, dl0.j<com.disney.wdpro.commons.monitor.i> jVar2, dl0.j<FakeLocationManager> jVar3) {
        return new a3(k1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.monitor.l c(k1 k1Var, y20.u uVar, com.disney.wdpro.commons.monitor.i iVar, FakeLocationManager fakeLocationManager) {
        return (com.disney.wdpro.commons.monitor.l) dl0.i.e(k1Var.o0(uVar, iVar, fakeLocationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.monitor.l get() {
        return c(this.module, (y20.u) this.secretConfigProvider.get(), (com.disney.wdpro.commons.monitor.i) this.locationManagerMonitorProvider.get(), (FakeLocationManager) this.fakeLocationManagerProvider.get());
    }
}
