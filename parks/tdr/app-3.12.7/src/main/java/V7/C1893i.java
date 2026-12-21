package V7;

/* JADX INFO: renamed from: V7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BasicInformationLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1893i implements p022b7.d<C1892h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<C1895k> f12122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<y> f12123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<W7.d> f12124c;

    public C1893i(p139k7.b<C1895k> bVar, p139k7.b<y> bVar2, p139k7.b<W7.d> bVar3) {
        this.f12122a = bVar;
        this.f12123b = bVar2;
        this.f12124c = bVar3;
    }

    public static C1893i a(p139k7.b<C1895k> bVar, p139k7.b<y> bVar2, p139k7.b<W7.d> bVar3) {
        return new C1893i(bVar, bVar2, bVar3);
    }

    public static C1892h c(C1895k c1895k, y yVar, W7.d dVar) {
        return new C1892h(c1895k, yVar, dVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1892h get() {
        return c(this.f12122a.get(), this.f12123b.get(), this.f12124c.get());
    }
}
