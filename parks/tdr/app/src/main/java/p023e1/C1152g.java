package p023e1;

import N0.G;
import java.util.Arrays;

/* JADX INFO: renamed from: e1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChunkIndex.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1152g implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f17103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f17104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f17105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f17106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f17107f;

    public C1152g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f17103b = iArr;
        this.f17104c = jArr;
        this.f17105d = jArr2;
        this.f17106e = jArr3;
        int length = iArr.length;
        this.f17102a = length;
        if (length > 0) {
            this.f17107f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f17107f = 0L;
        }
    }

    public int a(long j5) {
        return G.g(this.f17106e, j5, true, true);
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        int iA = a(j5);
        K k5 = new K(this.f17106e[iA], this.f17104c[iA]);
        if (k5.f17000a >= j5 || iA == this.f17102a - 1) {
            return new J.a(k5);
        }
        int i5 = iA + 1;
        return new J.a(k5, new K(this.f17106e[i5], this.f17104c[i5]));
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p023e1.J
    public long m() {
        return this.f17107f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f17102a + ", sizes=" + Arrays.toString(this.f17103b) + ", offsets=" + Arrays.toString(this.f17104c) + ", timeUs=" + Arrays.toString(this.f17106e) + ", durationsUs=" + Arrays.toString(this.f17105d) + ")";
    }
}
