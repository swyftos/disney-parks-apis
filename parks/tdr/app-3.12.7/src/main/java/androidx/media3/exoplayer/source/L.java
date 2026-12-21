package androidx.media3.exoplayer.source;

/* JADX INFO: compiled from: WrappingMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class L extends AbstractC2362c<Void> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Void f20543l = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final r f20544k;

    protected L(r rVar) {
        this.f20544k = rVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC2362c
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final r.b C(Void r10, r.b bVar) {
        return H(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC2362c
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final long D(Void r10, long j10, r.b bVar) {
        return J(j10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC2362c
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final int E(Void r10, int i10) {
        return L(i10);
    }

    protected abstract void N(J0.E e10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC2362c
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final void F(Void r10, r rVar, J0.E e10) {
        N(e10);
    }

    protected final void P() {
        G(f20543l, this.f20544k);
    }

    protected void Q() {
        P();
    }

    @Override // androidx.media3.exoplayer.source.r
    public J0.u c() {
        return this.f20544k.c();
    }

    @Override // androidx.media3.exoplayer.source.r
    public void j(J0.u uVar) {
        this.f20544k.j(uVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public boolean o() {
        return this.f20544k.o();
    }

    @Override // androidx.media3.exoplayer.source.r
    public J0.E p() {
        return this.f20544k.p();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC2362c, androidx.media3.exoplayer.source.AbstractC2360a
    protected final void y(O0.o oVar) {
        super.y(oVar);
        Q();
    }

    protected r.b H(r.b bVar) {
        return bVar;
    }

    protected int L(int i10) {
        return i10;
    }

    protected long J(long j10, r.b bVar) {
        return j10;
    }
}
