package p042d1;

import M0.G;
import java.util.Arrays;

/* JADX INFO: renamed from: d1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChunkIndex.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3272g implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f32610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f32611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f32612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f32613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f32614f;

    public C3272g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f32610b = iArr;
        this.f32611c = jArr;
        this.f32612d = jArr2;
        this.f32613e = jArr3;
        int length = iArr.length;
        this.f32609a = length;
        if (length > 0) {
            this.f32614f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f32614f = 0L;
        }
    }

    public int a(long j10) {
        return G.g(this.f32613e, j10, true, true);
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        int iA = a(j10);
        K k10 = new K(this.f32613e[iA], this.f32611c[iA]);
        if (k10.f32507a >= j10 || iA == this.f32609a - 1) {
            return new J.a(k10);
        }
        int i10 = iA + 1;
        return new J.a(k10, new K(this.f32613e[i10], this.f32611c[i10]));
    }

    @Override // p042d1.J
    public boolean g() {
        return true;
    }

    @Override // p042d1.J
    public long m() {
        return this.f32614f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f32609a + ", sizes=" + Arrays.toString(this.f32610b) + ", offsets=" + Arrays.toString(this.f32611c) + ", timeUs=" + Arrays.toString(this.f32613e) + ", durationsUs=" + Arrays.toString(this.f32612d) + ")";
    }
}
