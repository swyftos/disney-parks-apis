package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nk implements fr4 {
    public final bq0 a;
    public final of0 b;
    public long c = -1;
    public long d = -1;

    public nk(bq0 bq0Var, of0 of0Var) {
        this.a = bq0Var;
        this.b = of0Var;
    }

    @Override // com.snap.camerakit.internal.fr4
    public final long a(fj5 fj5Var) {
        long j = this.d;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.d = -1L;
        return j2;
    }

    @Override // com.snap.camerakit.internal.fr4
    public final void a(long j) {
        long[] jArr = this.b.a;
        this.d = jArr[up3.s(jArr, j, true)];
    }

    @Override // com.snap.camerakit.internal.fr4
    public final bd2 a() {
        long j = this.c;
        if (j != -1) {
            return new r50(this.a, j);
        }
        throw new IllegalStateException();
    }
}
