package V7;

/* JADX INFO: renamed from: V7.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OptionalInformationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1899o implements p022b7.d<C1898n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Q7.f> f12151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<p075f8.f> f12152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<p192o8.b> f12153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<W7.d> f12154d;

    public C1899o(p139k7.b<Q7.f> bVar, p139k7.b<p075f8.f> bVar2, p139k7.b<p192o8.b> bVar3, p139k7.b<W7.d> bVar4) {
        this.f12151a = bVar;
        this.f12152b = bVar2;
        this.f12153c = bVar3;
        this.f12154d = bVar4;
    }

    public static C1899o a(p139k7.b<Q7.f> bVar, p139k7.b<p075f8.f> bVar2, p139k7.b<p192o8.b> bVar3, p139k7.b<W7.d> bVar4) {
        return new C1899o(bVar, bVar2, bVar3, bVar4);
    }

    public static C1898n c(Q7.f fVar, p075f8.f fVar2, p192o8.b bVar, W7.d dVar) {
        return new C1898n(fVar, fVar2, bVar, dVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1898n get() {
        return c(this.f12151a.get(), this.f12152b.get(), this.f12153c.get(), this.f12154d.get());
    }
}
