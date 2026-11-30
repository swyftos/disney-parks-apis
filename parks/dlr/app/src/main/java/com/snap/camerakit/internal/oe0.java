package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oe0 extends AtomicInteger implements gc0 {
    public final ik3 a;
    public final bz0 b;
    public ap0 c;
    public int d;
    public long e;
    public volatile boolean f;

    public oe0(ik3 ik3Var, bz0 bz0Var) {
        this.a = ik3Var;
        this.b = bz0Var;
        this.c = bz0Var.e;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        oe0[] oe0VarArr;
        oe0[] oe0VarArr2;
        if (this.f) {
            return;
        }
        this.f = true;
        bz0 bz0Var = this.b;
        do {
            oe0VarArr = (oe0[]) bz0Var.c.get();
            int length = oe0VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (oe0VarArr[i] == this) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                oe0VarArr2 = bz0.j;
            } else {
                oe0[] oe0VarArr3 = new oe0[length - 1];
                System.arraycopy(oe0VarArr, 0, oe0VarArr3, 0, i);
                System.arraycopy(oe0VarArr, i + 1, oe0VarArr3, i, (length - i) - 1);
                oe0VarArr2 = oe0VarArr3;
            }
        } while (!a0.d1.a(bz0Var.c, oe0VarArr, oe0VarArr2));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.f;
    }
}
