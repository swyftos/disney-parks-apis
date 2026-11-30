package b7;

/* JADX INFO: loaded from: classes13.dex */
public final class j1 extends w {
    private final e6.r f;

    private j1(e6.d0 d0Var, e6.r rVar) {
        super(d0Var);
        this.f = rVar;
    }

    public static j1 s(e6.d0 d0Var, e6.r rVar) {
        return d0Var instanceof j1 ? new j1(((j1) d0Var).e, rVar) : new j1(d0Var, rVar);
    }

    @Override // b7.w, e6.d0
    public e6.d0.c o(int i, e6.d0.c cVar, long j) {
        super.o(i, cVar, j);
        e6.r rVar = this.f;
        cVar.c = rVar;
        e6.r.h hVar = rVar.b;
        cVar.b = hVar != null ? hVar.h : null;
        return cVar;
    }
}
