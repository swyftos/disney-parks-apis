package j7;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    public int d(long j) {
        return h6.q0.h(this.e, j, true, true);
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.f;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        int iD = d(j);
        o0 o0Var = new o0(this.e[iD], this.c[iD]);
        if (o0Var.a >= j || iD == this.a - 1) {
            return new n0.a(o0Var);
        }
        int i = iD + 1;
        return new n0.a(o0Var, new o0(this.e[i], this.c[i]));
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
