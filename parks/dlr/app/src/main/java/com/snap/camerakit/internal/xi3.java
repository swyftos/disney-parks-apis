package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xi3 extends gr2 {
    public final ik3 a;
    public final Object[] b;
    public int c;
    public boolean d;
    public volatile boolean e;

    public xi3(ik3 ik3Var, Object[] objArr) {
        this.a = ik3Var;
        this.b = objArr;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        this.d = true;
        return 1;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.e = true;
    }

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.c = this.b.length;
    }

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.c == this.b.length;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        int i = this.c;
        Object[] objArr = this.b;
        if (i == objArr.length) {
            return null;
        }
        this.c = i + 1;
        Object obj = objArr[i];
        Objects.requireNonNull(obj, "The array element is null");
        return obj;
    }
}
