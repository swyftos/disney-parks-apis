package w00;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class u3 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<s70.x> configSourceProvider;
    private final dl0.j<List<s70.k>> itemsProvider;
    private final k1 module;
    private final dl0.j<s70.i0> strategyProvider;

    private u3(k1 k1Var, dl0.j<List<s70.k>> jVar, dl0.j<s70.i0> jVar2, dl0.j<s70.x> jVar3) {
        this.module = k1Var;
        this.itemsProvider = jVar;
        this.strategyProvider = jVar2;
        this.configSourceProvider = jVar3;
    }

    public static u3 a(k1 k1Var, dl0.j<List<s70.k>> jVar, dl0.j<s70.i0> jVar2, dl0.j<s70.x> jVar3) {
        return new u3(k1Var, jVar, jVar2, jVar3);
    }

    public static androidx.lifecycle.r1 c(k1 k1Var, List<s70.k> list, s70.i0 i0Var, s70.x xVar) {
        return (androidx.lifecycle.r1) dl0.i.e(k1Var.I0(list, i0Var, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (List) this.itemsProvider.get(), (s70.i0) this.strategyProvider.get(), (s70.x) this.configSourceProvider.get());
    }
}
