package kp;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<l0> ioDispatcherProvider;

    private b(dl0.j<l0> jVar) {
        this.ioDispatcherProvider = jVar;
    }

    public static b a(dl0.j<l0> jVar) {
        return new b(jVar);
    }

    public static a c(l0 l0Var) {
        return new a(l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((l0) this.ioDispatcherProvider.get());
    }
}
