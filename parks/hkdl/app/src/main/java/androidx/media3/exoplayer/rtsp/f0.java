package androidx.media3.exoplayer.rtsp;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f0 implements b.a {
    private final long a;

    public f0(long j) {
        this.a = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.b.a
    public b b(int i) {
        e0 e0Var = new e0(this.a);
        e0Var.open(t6.b.a(i * 2));
        return e0Var;
    }
}
