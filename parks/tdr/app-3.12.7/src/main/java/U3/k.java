package U3;

import com.disney.id.android.InterfaceC2539h;

/* JADX INFO: compiled from: OneIDModule_ProvideConnectivityFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k implements p022b7.d<InterfaceC2539h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11690a;

    public k(C1870e c1870e) {
        this.f11690a = c1870e;
    }

    public static k a(C1870e c1870e) {
        return new k(c1870e);
    }

    public static InterfaceC2539h c(C1870e c1870e) {
        return (InterfaceC2539h) p022b7.g.e(c1870e.f());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2539h get() {
        return c(this.f11690a);
    }
}
