package e7;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g implements n0 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    private final long f;

    public g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length > 0) {
            this.f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f = 0L;
        }
    }

    public int b(long j) {
        return z5.t0.h(this.e, j, true, true);
    }

    @Override // e7.n0
    public n0.a c(long j) {
        int iB = b(j);
        o0 o0Var = new o0(this.e[iB], this.c[iB]);
        if (o0Var.a >= j || iB == this.a - 1) {
            return new n0.a(o0Var);
        }
        int i = iB + 1;
        return new n0.a(o0Var, new o0(this.e[i], this.c[i]));
    }

    @Override // e7.n0
    public boolean d() {
        return true;
    }

    @Override // e7.n0
    public long i() {
        return this.f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
