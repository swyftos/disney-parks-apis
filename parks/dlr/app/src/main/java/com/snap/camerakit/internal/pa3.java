package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pa3 implements si3 {
    public int b;
    public int c;
    public int d = 0;
    public p73[] e = new p73[100];
    public final p73[] a = new p73[1];

    public final synchronized void a() {
        int i = this.b;
        int i2 = up3.a;
        int iMax = Math.max(0, ((i + 65535) / 65536) - this.c);
        int i3 = this.d;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.e, iMax, i3, (Object) null);
        this.d = iMax;
    }

    public final synchronized void b(int i) {
        boolean z = i < this.b;
        this.b = i;
        if (z) {
            a();
        }
    }

    public final synchronized void c(p73[] p73VarArr) {
        try {
            int i = this.d;
            int length = p73VarArr.length + i;
            p73[] p73VarArr2 = this.e;
            if (length >= p73VarArr2.length) {
                this.e = (p73[]) Arrays.copyOf(p73VarArr2, Math.max(p73VarArr2.length * 2, i + p73VarArr.length));
            }
            for (p73 p73Var : p73VarArr) {
                p73[] p73VarArr3 = this.e;
                int i2 = this.d;
                this.d = i2 + 1;
                p73VarArr3[i2] = p73Var;
            }
            this.c -= p73VarArr.length;
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }
}
