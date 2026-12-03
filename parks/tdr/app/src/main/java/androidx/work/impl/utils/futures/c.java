package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.f;

/* JADX INFO: compiled from: SettableFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c<V> extends a<V> {
    private c() {
    }

    public static <V> c<V> u() {
        return new c<>();
    }

    @Override // androidx.work.impl.utils.futures.a
    public boolean q(V v4) {
        return super.q(v4);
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
