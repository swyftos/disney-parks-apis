package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class n1 implements dl0.e<qm.m> {
    private final k1 module;
    private final dl0.j<y20.u> parkLibSecretConfigProvider;

    private n1(k1 k1Var, dl0.j<y20.u> jVar) {
        this.module = k1Var;
        this.parkLibSecretConfigProvider = jVar;
    }

    public static n1 a(k1 k1Var, dl0.j<y20.u> jVar) {
        return new n1(k1Var, jVar);
    }

    public static qm.m c(k1 k1Var, y20.u uVar) {
        return (qm.m) dl0.i.e(k1Var.B(uVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm.m get() {
        return c(this.module, (y20.u) this.parkLibSecretConfigProvider.get());
    }
}
