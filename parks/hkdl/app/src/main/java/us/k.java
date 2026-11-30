package us;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<l0> backgroundDispatcherProvider;
    private final dl0.j<qt.m> facilityManagerProvider;

    private k(dl0.j<qt.m> jVar, dl0.j<l0> jVar2) {
        this.facilityManagerProvider = jVar;
        this.backgroundDispatcherProvider = jVar2;
    }

    public static k a(dl0.j<qt.m> jVar, dl0.j<l0> jVar2) {
        return new k(jVar, jVar2);
    }

    public static j c(qt.m mVar, l0 l0Var) {
        return new j(mVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((qt.m) this.facilityManagerProvider.get(), (l0) this.backgroundDispatcherProvider.get());
    }
}
