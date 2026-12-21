package U3;

import com.disney.id.android.InterfaceC2543l;

/* JADX INFO: compiled from: OneIDModule_ProvideHeadlessListenerHolderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r implements p022b7.d<InterfaceC2543l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11705a;

    public r(C1870e c1870e) {
        this.f11705a = c1870e;
    }

    public static r a(C1870e c1870e) {
        return new r(c1870e);
    }

    public static InterfaceC2543l c(C1870e c1870e) {
        return (InterfaceC2543l) p022b7.g.e(c1870e.m());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2543l get() {
        return c(this.f11705a);
    }
}
