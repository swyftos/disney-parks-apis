package U3;

import com.disney.id.android.InterfaceC2550n;

/* JADX INFO: compiled from: OneIDModule_ProvideMigrationHandlerFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y implements p022b7.d<InterfaceC2550n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11717a;

    public y(C1870e c1870e) {
        this.f11717a = c1870e;
    }

    public static y a(C1870e c1870e) {
        return new y(c1870e);
    }

    public static InterfaceC2550n c(C1870e c1870e) {
        return (InterfaceC2550n) p022b7.g.e(c1870e.t());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2550n get() {
        return c(this.f11717a);
    }
}
