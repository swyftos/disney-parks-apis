package androidx.media3.exoplayer.source;

/* JADX INFO: compiled from: WrappingMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class L extends AbstractC0889c<Void> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Void f11191l = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final r f11192k;

    protected L(r rVar) {
        this.f11192k = rVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC0889c
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final r.b C(Void r5, r.b bVar) {
        return H(bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC0889c
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final long D(Void r5, long j5, r.b bVar) {
        return J(j5, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC0889c
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final int E(Void r5, int i5) {
        return L(i5);
    }

    protected abstract void N(K0.E e5);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.AbstractC0889c
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final void F(Void r5, r rVar, K0.E e5) {
        N(e5);
    }

    protected final void P() {
        G(f11191l, this.f11192k);
    }

    protected void Q() {
        P();
    }

    @Override // androidx.media3.exoplayer.source.r
    public void c(K0.u uVar) {
        this.f11192k.c(uVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public K0.u e() {
        return this.f11192k.e();
    }

    @Override // androidx.media3.exoplayer.source.r
    public boolean o() {
        return this.f11192k.o();
    }

    @Override // androidx.media3.exoplayer.source.r
    public K0.E p() {
        return this.f11192k.p();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC0889c, androidx.media3.exoplayer.source.AbstractC0887a
    protected final void y(P0.o oVar) {
        super.y(oVar);
        Q();
    }

    protected r.b H(r.b bVar) {
        return bVar;
    }

    protected int L(int i5) {
        return i5;
    }

    protected long J(long j5, r.b bVar) {
        return j5;
    }
}
