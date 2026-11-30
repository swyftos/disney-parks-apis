package x7;

import e7.j0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class a extends e7.j implements i {
    private final long i;
    private final int j;
    private final int k;
    private final boolean l;
    private final long m;

    public a(long j, long j2, j0.a aVar, boolean z) {
        this(j, j2, aVar.f, aVar.c, z, true);
    }

    @Override // x7.i
    public long a(long j) {
        return j(j);
    }

    @Override // x7.i
    public long e() {
        return this.i;
    }

    @Override // x7.i
    public long g() {
        return this.m;
    }

    @Override // x7.i
    public int h() {
        return this.j;
    }

    public a l(long j) {
        return new a(j, this.i, this.j, this.k, this.l, false);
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
