package V7;

/* JADX INFO: renamed from: V7.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RequiredInformationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1904u implements p022b7.d<C1903t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<G7.d> f12183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<Q7.f> f12184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p075f8.f> f12185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<W7.d> f12186d;

    public C1904u(p139k7.b<G7.d> bVar, p139k7.b<Q7.f> bVar2, p139k7.b<p075f8.f> bVar3, p139k7.b<W7.d> bVar4) {
        this.f12183a = bVar;
        this.f12184b = bVar2;
        this.f12185c = bVar3;
        this.f12186d = bVar4;
    }

    public static C1904u a(p139k7.b<G7.d> bVar, p139k7.b<Q7.f> bVar2, p139k7.b<p075f8.f> bVar3, p139k7.b<W7.d> bVar4) {
        return new C1904u(bVar, bVar2, bVar3, bVar4);
    }

    public static C1903t c(G7.d dVar, Q7.f fVar, p075f8.f fVar2, W7.d dVar2) {
        return new C1903t(dVar, fVar, fVar2, dVar2);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1903t get() {
        return c(this.f12183a.get(), this.f12184b.get(), this.f12185c.get(), this.f12186d.get());
    }
}
