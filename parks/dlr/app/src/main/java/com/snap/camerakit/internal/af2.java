package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class af2 implements el1 {
    public final t70 a;
    public final int b;
    public final int c;
    public int d;
    public int e;

    public af2(ar0 ar0Var) {
        t70 t70Var = ar0Var.b;
        this.a = t70Var;
        t70Var.l(12);
        this.c = t70Var.s() & 255;
        this.b = t70Var.s();
    }

    @Override // com.snap.camerakit.internal.el1
    public final int a() {
        return -1;
    }

    @Override // com.snap.camerakit.internal.el1
    public final int b() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.el1
    public final int c() {
        int i = this.c;
        if (i == 8) {
            return this.a.p();
        }
        if (i == 16) {
            return this.a.u();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        int iP = this.a.p();
        this.e = iP;
        return (iP & n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER) >> 4;
    }
}
