package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x65 implements ki3 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;

    public x65(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final boolean a() {
        return true;
    }

    @Override // com.snap.camerakit.internal.bd2
    public final zs1 b(long j) {
        int iS = up3.s(this.a, j, true);
        long[] jArr = this.a;
        long j2 = jArr[iS];
        long[] jArr2 = this.b;
        ox2 ox2Var = new ox2(j2, jArr2[iS]);
        if (j2 >= j || iS == jArr.length - 1) {
            return new zs1(ox2Var, ox2Var);
        }
        int i = iS + 1;
        return new zs1(ox2Var, new ox2(jArr[i], jArr2[i]));
    }

    @Override // com.snap.camerakit.internal.bd2
    public final long c() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long a(long j) {
        return this.a[up3.s(this.b, j, true)];
    }

    @Override // com.snap.camerakit.internal.ki3
    public final long b() {
        return this.d;
    }
}
