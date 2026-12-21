package U3;

import com.disney.id.android.InterfaceC2542k;

/* JADX INFO: compiled from: OneIDModule_ProvideGuestFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q implements p022b7.d<InterfaceC2542k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11704a;

    public q(C1870e c1870e) {
        this.f11704a = c1870e;
    }

    public static q a(C1870e c1870e) {
        return new q(c1870e);
    }

    public static InterfaceC2542k c(C1870e c1870e) {
        return (InterfaceC2542k) p022b7.g.e(c1870e.l());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2542k get() {
        return c(this.f11704a);
    }
}
