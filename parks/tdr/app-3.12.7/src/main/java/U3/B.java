package U3;

import com.disney.id.android.V;

/* JADX INFO: compiled from: OneIDModule_ProvideRecoveryContextFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class B implements p022b7.d<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11638a;

    public B(C1870e c1870e) {
        this.f11638a = c1870e;
    }

    public static B a(C1870e c1870e) {
        return new B(c1870e);
    }

    public static V c(C1870e c1870e) {
        return (V) p022b7.g.e(c1870e.w());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public V get() {
        return c(this.f11638a);
    }
}
