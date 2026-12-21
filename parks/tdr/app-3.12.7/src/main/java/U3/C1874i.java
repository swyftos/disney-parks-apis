package U3;

import com.disney.id.android.services.BundlerService;

/* JADX INFO: renamed from: U3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OneIDModule_ProvideBundlerServiceFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C1874i implements p022b7.d<BundlerService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1870e f11687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p221qb.z> f11688b;

    public C1874i(C1870e c1870e, p139k7.b<p221qb.z> bVar) {
        this.f11687a = c1870e;
        this.f11688b = bVar;
    }

    public static C1874i a(C1870e c1870e, p139k7.b<p221qb.z> bVar) {
        return new C1874i(c1870e, bVar);
    }

    public static BundlerService c(C1870e c1870e, p221qb.z zVar) {
        return (BundlerService) p022b7.g.e(c1870e.d(zVar));
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BundlerService get() {
        return c(this.f11687a, this.f11688b.get());
    }
}
