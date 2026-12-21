package U3;

import com.disney.id.android.Y;

/* JADX INFO: compiled from: OneIDModule_ProvideSCALPControllerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class E implements p022b7.d<Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11641a;

    public E(C1870e c1870e) {
        this.f11641a = c1870e;
    }

    public static E a(C1870e c1870e) {
        return new E(c1870e);
    }

    public static Y c(C1870e c1870e) {
        return (Y) p022b7.g.e(c1870e.z());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Y get() {
        return c(this.f11641a);
    }
}
