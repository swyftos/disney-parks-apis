package us;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<l0> backgroundDispatcherProvider;
    private final dl0.j<qt.m> facilityManagerProvider;

    private o(dl0.j<qt.m> jVar, dl0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static o a(dl0.j<qt.m> jVar, dl0.j<l0> jVar2) {
        return new o(jVar, jVar2);
    }

    public static n c(qt.m mVar, l0 l0Var) {
        return new n(mVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((qt.m) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
