package z6;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class n1 extends h<Void> {
    private static final Void l = null;
    protected final d0 k;

    protected n1(d0 d0Var) {
        this.k = d0Var;
    }

    @Override // z6.h, z6.a
    protected final void D(c6.d0 d0Var) {
        super.D(d0Var);
        V();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z6.h
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final d0.b H(Void r1, d0.b bVar) {
        return N(bVar);
    }

    protected d0.b N(d0.b bVar) {
        return bVar;
    }

    protected long O(long j, d0.b bVar) {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z6.h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final long I(Void r1, long j, d0.b bVar) {
        return O(j, bVar);
    }

    protected int Q(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z6.h
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final int J(Void r1, int i) {
        return Q(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z6.h
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void K(Void r1, d0 d0Var, x5.d0 d0Var2) {
        T(d0Var2);
    }

    protected abstract void T(x5.d0 d0Var);

    protected final void U() {
        L(l, this.k);
    }

    protected void V() {
        U();
    }

    @Override // z6.d0
    public x5.r a() {
        return this.k.a();
    }

    @Override // z6.d0
    public void d(x5.r rVar) {
        this.k.d(rVar);
    }

    @Override // z6.d0
    public x5.d0 h() {
        return this.k.h();
    }

    @Override // z6.d0
    public boolean s() {
        return this.k.s();
    }
}
