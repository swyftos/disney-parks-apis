package p000jp;

import dl0.j;
import hp.d;
import kotlinx.coroutines.l0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<b> {
    private final j<d> arcRepositoryProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<n> crashHelperProvider;
    private final j<l0> mainDispatcherProvider;

    private e(j<d> jVar, j<n> jVar2, j<l0> jVar3, j<l0> jVar4) {
        this.arcRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.coroutineDispatcherProvider = jVar3;
        this.mainDispatcherProvider = jVar4;
    }

    public static e a(j<d> jVar, j<n> jVar2, j<l0> jVar3, j<l0> jVar4) {
        return new e(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(d dVar, n nVar, l0 l0Var, l0 l0Var2) {
        return new b(dVar, nVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((d) this.arcRepositoryProvider.get(), (n) this.crashHelperProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
