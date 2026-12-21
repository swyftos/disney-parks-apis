package p289w1;

import M0.G;
import android.util.Pair;
import p042d1.J;
import p042d1.K;
import p224r1.l;

/* JADX INFO: compiled from: MlltSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f57896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f57897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f57898c;

    private c(long[] jArr, long[] jArr2, long j10) {
        this.f57896a = jArr;
        this.f57897b = jArr2;
        this.f57898c = j10 == -9223372036854775807L ? G.L0(jArr2[jArr2.length - 1]) : j10;
    }

    public static c a(long j10, l lVar, long j11) {
        int length = lVar.f50980e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (lVar.f50978c + lVar.f50980e[i12]);
            j12 += (long) (lVar.f50979d + lVar.f50981f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new c(jArr, jArr2, j11);
    }

    private static Pair<Long, Long> b(long j10, long[] jArr, long[] jArr2) {
        int iG = G.g(jArr, j10, true, true);
        long j11 = jArr[iG];
        long j12 = jArr2[iG];
        int i10 = iG + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        Pair<Long, Long> pairB = b(G.h1(G.p(j10, 0L, this.f57898c)), this.f57897b, this.f57896a);
        return new J.a(new K(G.L0(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue()));
    }

    @Override // p289w1.g
    public long f() {
        return -1L;
    }

    @Override // p042d1.J
    public boolean g() {
        return true;
    }

    @Override // p289w1.g
    public long h(long j10) {
        return G.L0(((Long) b(j10, this.f57896a, this.f57897b).second).longValue());
    }

    @Override // p289w1.g
    public int l() {
        return -2147483647;
    }

    @Override // p042d1.J
    public long m() {
        return this.f57898c;
    }
}
