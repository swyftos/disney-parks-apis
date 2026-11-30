package i6;

import j6.i;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h implements f {
    private final e7.g a;
    private final long b;

    public h(e7.g gVar, long j) {
        this.a = gVar;
        this.b = j;
    }

    @Override // i6.f
    public long a(long j) {
        return this.a.e[(int) j] - this.b;
    }

    @Override // i6.f
    public boolean b() {
        return true;
    }

    @Override // i6.f
    public long c(long j, long j2) {
        return this.a.d[(int) j];
    }

    @Override // i6.f
    public long d(long j, long j2) {
        return 0L;
    }

    @Override // i6.f
    public long e(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // i6.f
    public long f(long j, long j2) {
        return this.a.b(j + this.b);
    }

    @Override // i6.f
    public long g(long j) {
        return this.a.a;
    }

    @Override // i6.f
    public long h() {
        return 0L;
    }

    @Override // i6.f
    public i i(long j) {
        e7.g gVar = this.a;
        int i = (int) j;
        return new i(null, gVar.c[i], gVar.b[i]);
    }

    @Override // i6.f
    public long j(long j, long j2) {
        return this.a.a;
    }
}
