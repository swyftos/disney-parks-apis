package da0;

/* JADX INFO: loaded from: classes30.dex */
final class r<T> implements ba0.h<T> {
    private final o a;
    private final String b;
    private final ba0.c c;
    private final ba0.g<T, byte[]> d;
    private final s e;

    r(o oVar, String str, ba0.c cVar, ba0.g<T, byte[]> gVar, s sVar) {
        this.a = oVar;
        this.b = str;
        this.c = cVar;
        this.d = gVar;
        this.e = sVar;
    }

    public static /* synthetic */ void b(Exception exc) {
    }

    @Override // ba0.h
    public void a(ba0.d<T> dVar) {
        c(dVar, new ba0.j() { // from class: da0.q
            @Override // ba0.j
            public final void a(Exception exc) {
                r.b(exc);
            }
        });
    }

    public void c(ba0.d<T> dVar, ba0.j jVar) {
        this.e.a(n.a().e(this.a).c(dVar).f(this.b).d(this.d).b(this.c).a(), jVar);
    }
}
