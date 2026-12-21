package U3;

import com.disney.id.android.InterfaceC2537f;
import com.disney.id.android.services.GCService;

/* JADX INFO: compiled from: OneIDModule_ProvideGCServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o implements p022b7.d<GCService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p221qb.z> f11698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<InterfaceC2537f> f11699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<String> f11700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p139k7.b<X3.a> f11701e;

    public o(C1870e c1870e, p139k7.b<p221qb.z> bVar, p139k7.b<InterfaceC2537f> bVar2, p139k7.b<String> bVar3, p139k7.b<X3.a> bVar4) {
        this.f11697a = c1870e;
        this.f11698b = bVar;
        this.f11699c = bVar2;
        this.f11700d = bVar3;
        this.f11701e = bVar4;
    }

    public static o a(C1870e c1870e, p139k7.b<p221qb.z> bVar, p139k7.b<InterfaceC2537f> bVar2, p139k7.b<String> bVar3, p139k7.b<X3.a> bVar4) {
        return new o(c1870e, bVar, bVar2, bVar3, bVar4);
    }

    public static GCService c(C1870e c1870e, p221qb.z zVar, InterfaceC2537f interfaceC2537f, String str, X3.a aVar) {
        return (GCService) p022b7.g.e(c1870e.j(zVar, interfaceC2537f, str, aVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GCService get() {
        return c(this.f11697a, this.f11698b.get(), this.f11699c.get(), this.f11700d.get(), this.f11701e.get());
    }
}
