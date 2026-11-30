package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g4 implements dl0.e<h10.k> {
    private final k1 module;
    private final dl0.j<h10.i> screenNameMappingsProvider;

    private g4(k1 k1Var, dl0.j<h10.i> jVar) {
        this.module = k1Var;
        this.screenNameMappingsProvider = jVar;
    }

    public static g4 a(k1 k1Var, dl0.j<h10.i> jVar) {
        return new g4(k1Var, jVar);
    }

    public static h10.k c(k1 k1Var, h10.i iVar) {
        return (h10.k) dl0.i.e(k1Var.U0(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h10.k get() {
        return c(this.module, (h10.i) this.screenNameMappingsProvider.get());
    }
}
