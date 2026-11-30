package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e0 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<eu.l0> modelProvider;
    private final d module;

    private e0(d dVar, dl0.j<eu.l0> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static e0 a(d dVar, dl0.j<eu.l0> jVar) {
        return new e0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, eu.l0 l0Var) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.B(l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (eu.l0) this.modelProvider.get());
    }
}
