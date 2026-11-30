package w00;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class w3 implements dl0.e<androidx.work.c> {
    private final k1 module;
    private final dl0.j<n0> parkDelegatingWorkerFactoryProvider;

    private w3(k1 k1Var, dl0.j<n0> jVar) {
        this.module = k1Var;
        this.parkDelegatingWorkerFactoryProvider = jVar;
    }

    public static w3 a(k1 k1Var, dl0.j<n0> jVar) {
        return new w3(k1Var, jVar);
    }

    public static androidx.work.c c(k1 k1Var, n0 n0Var) {
        return (androidx.work.c) dl0.i.e(k1Var.K0(n0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.work.c get() {
        return c(this.module, (n0) this.parkDelegatingWorkerFactoryProvider.get());
    }
}
