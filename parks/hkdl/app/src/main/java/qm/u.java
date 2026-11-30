package qm;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u implements dl0.e<r> {
    private final dl0.j<n> crashHelperProvider;
    private final dl0.j<l0> ioDispatcherProvider;
    private final dl0.j<t> pendingStoreProvider;

    private u(dl0.j<t> jVar, dl0.j<n> jVar2, dl0.j<l0> jVar3) {
        this.pendingStoreProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.ioDispatcherProvider = jVar3;
    }

    public static u a(dl0.j<t> jVar, dl0.j<n> jVar2, dl0.j<l0> jVar3) {
        return new u(jVar, jVar2, jVar3);
    }

    public static r c(t tVar, n nVar, l0 l0Var) {
        return new r(tVar, nVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((t) this.pendingStoreProvider.get(), (n) this.crashHelperProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
