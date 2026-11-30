package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w2 implements dl0.e<k20.a> {
    private final dl0.j<pv.o> hkdlFDSFacilityProvider;
    private final c2 module;

    private w2(c2 c2Var, dl0.j<pv.o> jVar) {
        this.module = c2Var;
        this.hkdlFDSFacilityProvider = jVar;
    }

    public static w2 a(c2 c2Var, dl0.j<pv.o> jVar) {
        return new w2(c2Var, jVar);
    }

    public static k20.a c(c2 c2Var, pv.o oVar) {
        return (k20.a) dl0.i.e(c2Var.t(oVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k20.a get() {
        return c(this.module, (pv.o) this.hkdlFDSFacilityProvider.get());
    }
}
