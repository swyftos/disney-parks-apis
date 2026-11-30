package o6;

import p6.i;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h implements f {
    private final j7.g a;
    private final long b;

    public h(j7.g gVar, long j) {
        this.a = gVar;
        this.b = j;
    }

    @Override // o6.f
    public boolean a() {
        return true;
    }

    @Override // o6.f
    public long b(long j, long j2) {
        return this.a.d[(int) j];
    }

    @Override // o6.f
    public long c(long j, long j2) {
        return 0L;
    }

    @Override // o6.f
    public long d(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // o6.f
    public long e(long j, long j2) {
        return this.a.d(j + this.b);
    }

    @Override // o6.f
    public long f(long j) {
        return this.a.a;
    }

    @Override // o6.f
    public long g() {
        return 0L;
    }

    @Override // o6.f
    public long getTimeUs(long j) {
        return this.a.e[(int) j] - this.b;
    }

    @Override // o6.f
    public i h(long j) {
        j7.g gVar = this.a;
        int i = (int) j;
        return new i(null, gVar.c[i], gVar.b[i]);
    }

    @Override // o6.f
    public long i(long j, long j2) {
        return this.a.a;
    }
}
