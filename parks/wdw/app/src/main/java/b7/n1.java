package b7;

/* JADX INFO: loaded from: classes13.dex */
public abstract class n1 extends h<Void> {
    private static final Void l = null;
    protected final d0 k;

    protected n1(d0 d0Var) {
        this.k = d0Var;
    }

    protected d0.b I(d0.b bVar) {
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b7.h
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final d0.b D(Void r1, d0.b bVar) {
        return I(bVar);
    }

    protected long K(long j, d0.b bVar) {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b7.h
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final long E(Void r1, long j, d0.b bVar) {
        return K(j, bVar);
    }

    protected int M(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b7.h
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final int F(Void r1, int i) {
        return M(i);
    }

    protected abstract void O(e6.d0 d0Var);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b7.h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void G(Void r1, d0 d0Var, e6.d0 d0Var2) {
        O(d0Var2);
    }

    protected final void Q() {
        H(l, this.k);
    }

    protected void R() {
        Q();
    }

    @Override // b7.d0
    public void c(e6.r rVar) {
        this.k.c(rVar);
    }

    @Override // b7.d0
    public e6.d0 getInitialTimeline() {
        return this.k.getInitialTimeline();
    }

    @Override // b7.d0
    public e6.r getMediaItem() {
        return this.k.getMediaItem();
    }

    @Override // b7.d0
    public boolean isSingleWindow() {
        return this.k.isSingleWindow();
    }

    @Override // b7.h, b7.a
    protected final void z(j6.x xVar) {
        super.z(xVar);
        R();
    }
}
