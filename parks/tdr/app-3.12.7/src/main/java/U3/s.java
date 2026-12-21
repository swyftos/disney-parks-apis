package U3;

import com.disney.id.android.InterfaceC2549m;

/* JADX INFO: compiled from: OneIDModule_ProvideInitializationCallbackHolderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s implements p022b7.d<InterfaceC2549m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11706a;

    public s(C1870e c1870e) {
        this.f11706a = c1870e;
    }

    public static s a(C1870e c1870e) {
        return new s(c1870e);
    }

    public static InterfaceC2549m c(C1870e c1870e) {
        return (InterfaceC2549m) p022b7.g.e(c1870e.n());
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2549m get() {
        return c(this.f11706a);
    }
}
