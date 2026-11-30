package e20;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class e implements dl0.e<d> {
    private final dl0.j<js.a> analyticsWatcherRepositoryProvider;
    private final dl0.j<l0> dispatcherProvider;

    private e(dl0.j<js.a> jVar, dl0.j<l0> jVar2) {
        this.analyticsWatcherRepositoryProvider = jVar;
        this.dispatcherProvider = jVar2;
    }

    public static e a(dl0.j<js.a> jVar, dl0.j<l0> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(js.a aVar, l0 l0Var) {
        return new d(aVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((js.a) this.analyticsWatcherRepositoryProvider.get(), (l0) this.dispatcherProvider.get());
    }
}
