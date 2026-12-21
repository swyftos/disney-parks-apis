package U3;

import com.disney.id.android.InterfaceC2537f;

/* JADX INFO: compiled from: OneIDModule_ProvideConfigHandlerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j implements p022b7.d<InterfaceC2537f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11689a;

    public j(C1870e c1870e) {
        this.f11689a = c1870e;
    }

    public static j a(C1870e c1870e) {
        return new j(c1870e);
    }

    public static InterfaceC2537f c(C1870e c1870e) {
        return (InterfaceC2537f) p022b7.g.e(c1870e.e());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2537f get() {
        return c(this.f11689a);
    }
}
