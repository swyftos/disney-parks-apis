package com.snap.camerakit.internal;

import java.util.Objects;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cg0 extends e13 {
    public final Object[] a;
    public int b;
    public volatile boolean c;

    public cg0(Object[] objArr) {
        this.a = objArr;
    }

    @Override // com.snap.camerakit.internal.me1
    public final int a(int i) {
        return 1;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void b() {
        this.c = true;
    }

    public abstract void c();

    @Override // com.snap.camerakit.internal.t83
    public final void clear() {
        this.b = this.a.length;
    }

    public abstract void d(long j);

    @Override // com.snap.camerakit.internal.t83
    public final boolean isEmpty() {
        return this.b == this.a.length;
    }

    @Override // com.snap.camerakit.internal.t83
    public final Object poll() {
        int i = this.b;
        Object[] objArr = this.a;
        if (i == objArr.length) {
            return null;
        }
        this.b = i + 1;
        Object obj = objArr[i];
        Objects.requireNonNull(obj, "array element is null");
        return obj;
    }

    @Override // com.snap.camerakit.internal.at0
    public final void a(long j) {
        if (xc1.b(j) && vl3.b(this, j) == 0) {
            if (j == LongCompanionObject.MAX_VALUE) {
                c();
            } else {
                d(j);
            }
        }
    }
}
