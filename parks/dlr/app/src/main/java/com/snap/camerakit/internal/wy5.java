package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wy5 extends AtomicInteger implements gc0 {
    public final k41 a;
    public final xy0 b;
    public final p86[] c;
    public Object[] d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy5(k41 k41Var, int i) {
        super(i);
        xy0 xy0Var = xy0.a;
        this.a = k41Var;
        this.b = xy0Var;
        p86[] p86VarArr = new p86[i];
        for (int i2 = 0; i2 < i; i2++) {
            p86VarArr[i2] = new p86(this, i2);
        }
        this.c = p86VarArr;
        this.d = new Object[i];
    }

    public final void a(int i) {
        p86[] p86VarArr = this.c;
        int length = p86VarArr.length;
        for (int i2 = 0; i2 < i; i2++) {
            p86 p86Var = p86VarArr[i2];
            p86Var.getClass();
            d04.a(p86Var);
        }
        while (true) {
            i++;
            if (i >= length) {
                return;
            }
            p86 p86Var2 = p86VarArr[i];
            p86Var2.getClass();
            d04.a(p86Var2);
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (getAndSet(0) > 0) {
            for (p86 p86Var : this.c) {
                p86Var.getClass();
                d04.a(p86Var);
            }
            this.d = null;
        }
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get() <= 0;
    }
}
