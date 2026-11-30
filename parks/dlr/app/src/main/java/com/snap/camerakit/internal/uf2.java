package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uf2 {
    public final int a;
    public final int b;
    public final zb3 c;
    public final int[] d;
    public final int[] e;

    public uf2(int i, int i2, int[] iArr, zb3 zb3Var) {
        vc0.j(zb3Var, "gles20Wrapper");
        this.a = i;
        this.b = i2;
        this.c = zb3Var;
        if (i <= 0) {
            throw new IllegalArgumentException("Invalid width of surface");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("Invalid height of surface");
        }
        if (iArr.length != 4) {
            throw new IllegalArgumentException("Invalid viewport parameters");
        }
        this.d = (int[]) iArr.clone();
        this.e = null;
    }

    public final void a() throws q72 {
        zb3 zb3Var = this.c;
        int[] iArr = this.d;
        zb3Var.getClass();
        vc0.j(iArr, "params");
        c23 c23Var = new c23(iArr[0], iArr[1], iArr[2], iArr[3]);
        zb3Var.e();
        c23Var.a();
        zb3Var.f("glViewport");
        zb3 zb3Var2 = this.c;
        zb3Var2.getClass();
        vw3 vw3Var = new vw3();
        zb3Var2.e();
        vw3Var.a();
        zb3Var2.f("glBindFramebuffer");
        if (this.e == null) {
            zb3 zb3Var3 = this.c;
            zb3Var3.getClass();
            e4 e4Var = new e4();
            zb3Var3.e();
            e4Var.a();
            zb3Var3.f("glDisable");
            return;
        }
        zb3 zb3Var4 = this.c;
        zb3Var4.getClass();
        bz bzVar = new bz();
        zb3Var4.e();
        bzVar.a();
        zb3Var4.f("glEnable");
        zb3 zb3Var5 = this.c;
        int[] iArr2 = this.e;
        zb3Var5.getClass();
        vc0.j(iArr2, "params");
        n31 n31Var = new n31(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
        zb3Var5.e();
        n31Var.a();
        zb3Var5.f("glScissor");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf2)) {
            return false;
        }
        uf2 uf2Var = (uf2) obj;
        if (this.a == uf2Var.a && this.b == uf2Var.b && Arrays.equals(this.d, uf2Var.d)) {
            return Arrays.equals(this.e, uf2Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.a * 31) + this.b) * 961)) * 31);
    }
}
