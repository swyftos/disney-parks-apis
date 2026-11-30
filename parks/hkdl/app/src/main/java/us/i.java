package us;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class i implements dl0.e<h> {
    private final dl0.j<l0> backgroundDispatcherProvider;
    private final dl0.j<qt.m> facilityManagerProvider;

    private i(dl0.j<qt.m> jVar, dl0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static i a(dl0.j<qt.m> jVar, dl0.j<l0> jVar2) {
        return new i(jVar, jVar2);
    }

    public static h c(qt.m mVar, l0 l0Var) {
        return new h(mVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((qt.m) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
