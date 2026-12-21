package p201p4;

import p123j4.b;
import p227r4.a;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class N implements b<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<a> f50006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<a> f50007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<AbstractC4788e> f50008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<U> f50009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p139k7.b<String> f50010e;

    public N(p139k7.b<a> bVar, p139k7.b<a> bVar2, p139k7.b<AbstractC4788e> bVar3, p139k7.b<U> bVar4, p139k7.b<String> bVar5) {
        this.f50006a = bVar;
        this.f50007b = bVar2;
        this.f50008c = bVar3;
        this.f50009d = bVar4;
        this.f50010e = bVar5;
    }

    public static N a(p139k7.b<a> bVar, p139k7.b<a> bVar2, p139k7.b<AbstractC4788e> bVar3, p139k7.b<U> bVar4, p139k7.b<String> bVar5) {
        return new N(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static M c(a aVar, a aVar2, Object obj, Object obj2, p139k7.b<String> bVar) {
        return new M(aVar, aVar2, (AbstractC4788e) obj, (U) obj2, bVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c(this.f50006a.get(), this.f50007b.get(), this.f50008c.get(), this.f50009d.get(), this.f50010e);
    }
}
