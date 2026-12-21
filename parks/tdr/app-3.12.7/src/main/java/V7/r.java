package V7;

/* JADX INFO: compiled from: OptionalInformationPreparationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class r implements p022b7.d<C1901q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<Y7.e> f12166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<S7.a> f12167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<O7.e> f12168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<W7.a> f12169d;

    public r(p139k7.b<Y7.e> bVar, p139k7.b<S7.a> bVar2, p139k7.b<O7.e> bVar3, p139k7.b<W7.a> bVar4) {
        this.f12166a = bVar;
        this.f12167b = bVar2;
        this.f12168c = bVar3;
        this.f12169d = bVar4;
    }

    public static r a(p139k7.b<Y7.e> bVar, p139k7.b<S7.a> bVar2, p139k7.b<O7.e> bVar3, p139k7.b<W7.a> bVar4) {
        return new r(bVar, bVar2, bVar3, bVar4);
    }

    public static C1901q c(Y7.e eVar, S7.a aVar, O7.e eVar2, W7.a aVar2) {
        return new C1901q(eVar, aVar, eVar2, aVar2);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1901q get() {
        return c(this.f12166a.get(), this.f12167b.get(), this.f12168c.get(), this.f12169d.get());
    }
}
