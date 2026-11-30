package xv;

import com.disney.hkdlprofile.lightbox.LightBoxSession;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k5 implements dl0.e<LightBoxSession> {
    private final e5 module;
    private final dl0.j<com.disney.wdpro.commons.monitor.v> reachabilityMonitorProvider;

    private k5(e5 e5Var, dl0.j<com.disney.wdpro.commons.monitor.v> jVar) {
        this.module = e5Var;
        this.reachabilityMonitorProvider = jVar;
    }

    public static k5 a(e5 e5Var, dl0.j<com.disney.wdpro.commons.monitor.v> jVar) {
        return new k5(e5Var, jVar);
    }

    public static LightBoxSession c(e5 e5Var, com.disney.wdpro.commons.monitor.v vVar) {
        return (LightBoxSession) dl0.i.e(e5Var.f(vVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LightBoxSession get() {
        return c(this.module, (com.disney.wdpro.commons.monitor.v) this.reachabilityMonitorProvider.get());
    }
}
