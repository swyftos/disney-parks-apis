package m90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class r<T> implements k90.h<T> {
    private final o a;
    private final String b;
    private final k90.c c;
    private final k90.g<T, byte[]> d;
    private final s e;

    r(o oVar, String str, k90.c cVar, k90.g<T, byte[]> gVar, s sVar) {
        this.a = oVar;
        this.b = str;
        this.c = cVar;
        this.d = gVar;
        this.e = sVar;
    }

    public static /* synthetic */ void b(Exception exc) {
    }

    @Override // k90.h
    public void a(k90.d<T> dVar) {
        c(dVar, new k90.j() { // from class: m90.q
            @Override // k90.j
            public final void a(Exception exc) {
                r.b(exc);
            }
        });
    }

    public void c(k90.d<T> dVar, k90.j jVar) {
        this.e.a(n.a().e(this.a).c(dVar).f(this.b).d(this.d).b(this.c).a(), jVar);
    }
}
