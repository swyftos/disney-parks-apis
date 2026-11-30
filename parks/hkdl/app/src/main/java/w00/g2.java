package w00;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g2 implements dl0.e<n0> {
    private final k1 module;
    private final dl0.j<Set<androidx.work.w0>> workFactorySetProvider;

    private g2(k1 k1Var, dl0.j<Set<androidx.work.w0>> jVar) {
        this.module = k1Var;
        this.workFactorySetProvider = jVar;
    }

    public static g2 a(k1 k1Var, dl0.j<Set<androidx.work.w0>> jVar) {
        return new g2(k1Var, jVar);
    }

    public static n0 c(k1 k1Var, Set<androidx.work.w0> set) {
        return (n0) dl0.i.e(k1Var.U(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n0 get() {
        return c(this.module, (Set) this.workFactorySetProvider.get());
    }
}
