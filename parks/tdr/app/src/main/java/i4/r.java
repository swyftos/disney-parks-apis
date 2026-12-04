package i4;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class r<T> implements g4.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f17807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g4.c f17809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g4.g<T, byte[]> f17810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f17811e;

    r(o oVar, String str, g4.c cVar, g4.g<T, byte[]> gVar, s sVar) {
        this.f17807a = oVar;
        this.f17808b = str;
        this.f17809c = cVar;
        this.f17810d = gVar;
        this.f17811e = sVar;
    }

    @Override // g4.h
    public void a(g4.d<T> dVar) {
        b(dVar, new g4.j() { // from class: i4.q
            @Override // g4.j
            public final void a(Exception exc) {
                r.c(exc);
            }
        });
    }

    @Override // g4.h
    public void b(g4.d<T> dVar, g4.j jVar) {
        this.f17811e.a(n.a().e(this.f17807a).c(dVar).f(this.f17808b).d(this.f17810d).b(this.f17809c).a(), jVar);
    }

    public static /* synthetic */ void c(Exception exc) {
    }
}
