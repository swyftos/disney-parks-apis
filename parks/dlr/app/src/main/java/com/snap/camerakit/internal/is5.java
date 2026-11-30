package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class is5 implements tg3 {
    public final tg3 a;
    public boolean b;
    public final /* synthetic */ k26 c;

    public is5(k26 k26Var, tg3 tg3Var) {
        this.c = k26Var;
        this.a = tg3Var;
    }

    @Override // com.snap.camerakit.internal.tg3
    public final void a() {
        this.a.a();
    }

    @Override // com.snap.camerakit.internal.tg3
    public final boolean isReady() {
        return this.c.d == -9223372036854775807L && this.a.isReady();
    }

    @Override // com.snap.camerakit.internal.tg3
    public final int a(sr4 sr4Var, fs0 fs0Var, int i) {
        if (this.c.d != -9223372036854775807L) {
            return -3;
        }
        if (this.b) {
            fs0Var.a = 4;
            return -4;
        }
        int iA = this.a.a(sr4Var, fs0Var, i);
        if (iA == -5) {
            th4 th4Var = sr4Var.b;
            th4Var.getClass();
            int i2 = th4Var.B;
            if (i2 != 0 || th4Var.C != 0) {
                k26 k26Var = this.c;
                k26Var.getClass();
                int i3 = k26Var.e != Long.MIN_VALUE ? 0 : th4Var.C;
                s54 s54Var = new s54(th4Var);
                s54Var.A = i2;
                s54Var.B = i3;
                sr4Var.b = new th4(s54Var);
            }
            return -5;
        }
        k26 k26Var2 = this.c;
        long j = k26Var2.e;
        if (j == Long.MIN_VALUE || ((iA != -4 || fs0Var.e < j) && !(iA == -3 && k26Var2.c() == Long.MIN_VALUE && !fs0Var.d))) {
            return iA;
        }
        fs0Var.b();
        fs0Var.a = 4;
        this.b = true;
        return -4;
    }

    @Override // com.snap.camerakit.internal.tg3
    public final int a(long j) {
        if (this.c.d != -9223372036854775807L) {
            return -3;
        }
        return this.a.a(j);
    }
}
