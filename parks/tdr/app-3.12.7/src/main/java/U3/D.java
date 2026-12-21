package U3;

import com.disney.id.android.X;

/* JADX INFO: compiled from: OneIDModule_ProvideSCALPConfigHandlerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class D implements p022b7.d<X> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11640a;

    public D(C1870e c1870e) {
        this.f11640a = c1870e;
    }

    public static D a(C1870e c1870e) {
        return new D(c1870e);
    }

    public static X c(C1870e c1870e) {
        return (X) p022b7.g.e(c1870e.y());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public X get() {
        return c(this.f11640a);
    }
}
