package c8;

import j7.j0;

/* JADX INFO: loaded from: classes13.dex */
final class a extends j7.j implements i {
    private final long i;
    private final int j;
    private final int k;
    private final boolean l;
    private final long m;

    public a(long j, long j2, j0.a aVar, boolean z) {
        this(j, j2, aVar.f, aVar.c, z, true);
    }

    @Override // c8.i
    public long a() {
        return this.i;
    }

    @Override // c8.i
    public int c() {
        return this.j;
    }

    public a g(long j) {
        return new a(j, this.i, this.j, this.k, this.l, false);
    }

    @Override // c8.i
    public long getDataEndPosition() {
        return this.m;
    }

    @Override // c8.i
    public long getTimeUs(long j) {
        return e(j);
    }

    public a(long j, long j2, int i, int i2, boolean z) {
        this(j, j2, i, i2, z, true);
    }

    private a(long j, long j2, int i, int i2, boolean z, boolean z2) {
        super(j, j2, i, i2, z, z2);
        this.i = j2;
        this.j = i;
        this.k = i2;
        this.l = z;
        this.m = j == -1 ? -1L : j;
    }
}
