package p097h4;

import p123j4.b;
import p175n4.e;
import p188o4.r;
import p227r4.a;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v implements b<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p139k7.b<a> f33980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p139k7.b<a> f33981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p139k7.b<e> f33982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p139k7.b<r> f33983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p139k7.b<p188o4.v> f33984e;

    public v(p139k7.b<a> bVar, p139k7.b<a> bVar2, p139k7.b<e> bVar3, p139k7.b<r> bVar4, p139k7.b<p188o4.v> bVar5) {
        this.f33980a = bVar;
        this.f33981b = bVar2;
        this.f33982c = bVar3;
        this.f33983d = bVar4;
        this.f33984e = bVar5;
    }

    public static v a(p139k7.b<a> bVar, p139k7.b<a> bVar2, p139k7.b<e> bVar3, p139k7.b<r> bVar4, p139k7.b<p188o4.v> bVar5) {
        return new v(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static t c(a aVar, a aVar2, e eVar, r rVar, p188o4.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c(this.f33980a.get(), this.f33981b.get(), this.f33982c.get(), this.f33983d.get(), this.f33984e.get());
    }
}
