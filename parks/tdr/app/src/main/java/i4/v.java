package i4;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v implements k4.b<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o7.b<s4.a> f17817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o7.b<s4.a> f17818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o7.b<o4.e> f17819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o7.b<p4.r> f17820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o7.b<p4.v> f17821e;

    public v(o7.b<s4.a> bVar, o7.b<s4.a> bVar2, o7.b<o4.e> bVar3, o7.b<p4.r> bVar4, o7.b<p4.v> bVar5) {
        this.f17817a = bVar;
        this.f17818b = bVar2;
        this.f17819c = bVar3;
        this.f17820d = bVar4;
        this.f17821e = bVar5;
    }

    public static v a(o7.b<s4.a> bVar, o7.b<s4.a> bVar2, o7.b<o4.e> bVar3, o7.b<p4.r> bVar4, o7.b<p4.v> bVar5) {
        return new v(bVar, bVar2, bVar3, bVar4, bVar5);
    }

    public static t c(s4.a aVar, s4.a aVar2, o4.e eVar, p4.r rVar, p4.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((s4.a) this.f17817a.get(), (s4.a) this.f17818b.get(), (o4.e) this.f17819c.get(), (p4.r) this.f17820d.get(), (p4.v) this.f17821e.get());
    }
}
