package U3;

import com.disney.id.android.InterfaceC2537f;

/* JADX INFO: compiled from: OneIDModule_ProvideLogGoUrlFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w implements p022b7.d<p221qb.v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<InterfaceC2537f> f11715b;

    public w(C1870e c1870e, p139k7.b<InterfaceC2537f> bVar) {
        this.f11714a = c1870e;
        this.f11715b = bVar;
    }

    public static w a(C1870e c1870e, p139k7.b<InterfaceC2537f> bVar) {
        return new w(c1870e, bVar);
    }

    public static p221qb.v c(C1870e c1870e, InterfaceC2537f interfaceC2537f) {
        return (p221qb.v) p022b7.g.e(c1870e.r(interfaceC2537f));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p221qb.v get() {
        return c(this.f11714a, this.f11715b.get());
    }
}
