package androidx.concurrent.futures;

/* JADX INFO: compiled from: ResolvableFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d<V> extends a<V> {
    private d() {
    }

    public static <V> d<V> z() {
        return new d<>();
    }

    @Override // androidx.concurrent.futures.a
    public boolean v(V v4) {
        return super.v(v4);
    }

    @Override // androidx.concurrent.futures.a
    public boolean w(Throwable th) {
        return super.w(th);
    }
}
