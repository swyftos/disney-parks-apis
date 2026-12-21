package U3;

import com.disney.id.android.InterfaceC2533b;

/* JADX INFO: renamed from: U3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule_ProvideBiometricSupportFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C1871f implements p022b7.d<InterfaceC2533b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11682a;

    public C1871f(C1870e c1870e) {
        this.f11682a = c1870e;
    }

    public static C1871f a(C1870e c1870e) {
        return new C1871f(c1870e);
    }

    public static InterfaceC2533b c(C1870e c1870e) {
        return (InterfaceC2533b) p022b7.g.e(c1870e.a());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2533b get() {
        return c(this.f11682a);
    }
}
