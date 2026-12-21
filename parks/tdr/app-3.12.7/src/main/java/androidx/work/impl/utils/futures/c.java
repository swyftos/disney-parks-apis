package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.f;

/* JADX INFO: compiled from: SettableFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c<V> extends a<V> {
    private c() {
    }

    public static <V> c<V> u() {
        return new c<>();
    }

    @Override // androidx.work.impl.utils.futures.a
    public boolean q(V v10) {
        return super.q(v10);
    }

    @Override // androidx.work.impl.utils.futures.a
    public boolean r(Throwable th) {
        return super.r(th);
    }

    @Override // androidx.work.impl.utils.futures.a
    public boolean s(f<? extends V> fVar) {
        return super.s(fVar);
    }
}
