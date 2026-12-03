package p114x1;

import N0.G;
import android.util.Pair;
import p023e1.J;
import p023e1.K;
import p091s1.l;

/* JADX INFO: compiled from: MlltSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f21320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f21321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21322c;

    private c(long[] jArr, long[] jArr2, long j5) {
        this.f21320a = jArr;
        this.f21321b = jArr2;
        this.f21322c = j5 == -9223372036854775807L ? G.L0(jArr2[jArr2.length - 1]) : j5;
    }

    public static c a(long j5, l lVar, long j6) {
        int length = lVar.f19791e.length;
        int i5 = length + 1;
        long[] jArr = new long[i5];
        long[] jArr2 = new long[i5];
        jArr[0] = j5;
        long j7 = 0;
        jArr2[0] = 0;
        for (int i6 = 1; i6 <= length; i6++) {
            int i7 = i6 - 1;
            j5 += (long) (lVar.f19789c + lVar.f19791e[i7]);
            j7 += (long) (lVar.f19790d + lVar.f19792f[i7]);
            jArr[i6] = j5;
            jArr2[i6] = j7;
        }
        return new c(jArr, jArr2, j6);
    }

    private static Pair<Long, Long> b(long j5, long[] jArr, long[] jArr2) {
        int iG = G.g(jArr, j5, true, true);
        long j6 = jArr[iG];
        long j7 = jArr2[iG];
        int i5 = iG + 1;
        if (i5 == jArr.length) {
            return Pair.create(Long.valueOf(j6), Long.valueOf(j7));
        }
        long j8 = jArr[i5];
        return Pair.create(Long.valueOf(j5), Long.valueOf(((long) ((j8 == j6 ? 0.0d : (j5 - j6) / (j8 - j6)) * (jArr2[i5] - j7))) + j7));
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        Pair<Long, Long> pairB = b(G.h1(G.p(j5, 0L, this.f21322c)), this.f21321b, this.f21320a);
        return new J.a(new K(G.L0(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue()));
    }

    @Override // p114x1.g
    public long g() {
        return -1L;
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p114x1.g
    public long j(long j5) {
        return G.L0(((Long) b(j5, this.f21320a, this.f21321b).second).longValue());
    }

    @Override // p114x1.g
    public int l() {
        return -2147483647;
    }

    @Override // p023e1.J
    public long m() {
        return this.f21322c;
    }
}
