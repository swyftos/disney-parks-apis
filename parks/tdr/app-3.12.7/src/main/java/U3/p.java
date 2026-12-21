package U3;

import com.disney.id.android.InterfaceC2537f;

/* JADX INFO: compiled from: OneIDModule_ProvideGCURLFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class p implements p022b7.d<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<InterfaceC2537f> f11703b;

    public p(C1870e c1870e, p139k7.b<InterfaceC2537f> bVar) {
        this.f11702a = c1870e;
        this.f11703b = bVar;
    }

    public static p a(C1870e c1870e, p139k7.b<InterfaceC2537f> bVar) {
        return new p(c1870e, bVar);
    }

    public static String c(C1870e c1870e, InterfaceC2537f interfaceC2537f) {
        return (String) p022b7.g.e(c1870e.k(interfaceC2537f));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.f11702a, this.f11703b.get());
    }
}
