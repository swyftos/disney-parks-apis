package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i2 implements dl0.e<qm.k> {
    private final dl0.j<pv.h> hkdlAnalyticsListenerProvider;
    private final c2 module;

    private i2(c2 c2Var, dl0.j<pv.h> jVar) {
        this.module = c2Var;
        this.hkdlAnalyticsListenerProvider = jVar;
    }

    public static i2 a(c2 c2Var, dl0.j<pv.h> jVar) {
        return new i2(c2Var, jVar);
    }

    public static qm.k c(c2 c2Var, pv.h hVar) {
        return (qm.k) dl0.i.e(c2Var.f(hVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm.k get() {
        return c(this.module, (pv.h) this.hkdlAnalyticsListenerProvider.get());
    }
}
