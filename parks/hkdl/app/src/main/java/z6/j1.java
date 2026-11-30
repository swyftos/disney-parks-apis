package z6;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j1 extends w {
    private final x5.r f;

    private j1(x5.d0 d0Var, x5.r rVar) {
        super(d0Var);
        this.f = rVar;
    }

    public static j1 s(x5.d0 d0Var, x5.r rVar) {
        return d0Var instanceof j1 ? new j1(((j1) d0Var).e, rVar) : new j1(d0Var, rVar);
    }

    @Override // z6.w
    public x5.d0.c o(int i, x5.d0.c cVar, long j) {
        super.o(i, cVar, j);
        x5.r rVar = this.f;
        cVar.c = rVar;
        x5.r.h hVar = rVar.b;
        cVar.b = hVar != null ? hVar.h : null;
        return cVar;
    }
}
