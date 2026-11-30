package v80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
final class r<T> implements t80.h<T> {
    private final o a;
    private final String b;
    private final t80.c c;
    private final t80.g<T, byte[]> d;
    private final s e;

    r(o oVar, String str, t80.c cVar, t80.g<T, byte[]> gVar, s sVar) {
        this.a = oVar;
        this.b = str;
        this.c = cVar;
        this.d = gVar;
        this.e = sVar;
    }

    public static /* synthetic */ void b(Exception exc) {
    }

    @Override // t80.h
    public void a(t80.d<T> dVar) {
        c(dVar, new t80.j() { // from class: v80.q
            @Override // t80.j
            public final void a(Exception exc) {
                r.b(exc);
            }
        });
    }

    public void c(t80.d<T> dVar, t80.j jVar) {
        this.e.a(n.a().e(this.a).c(dVar).f(this.b).d(this.d).b(this.c).a(), jVar);
    }
}
