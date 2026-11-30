package com.snap.camerakit.internal;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ma implements Closeable {
    public final zb3 a;
    public final int b;
    public final int c;
    public final AtomicBoolean d = new AtomicBoolean();

    public ma(zb3 zb3Var, int i, String str) throws q72 {
        this.a = zb3Var;
        this.b = i;
        vc0.j(zb3Var, "gles20Wrapper");
        qd5 qd5Var = new qd5(i);
        zb3Var.e();
        Object objA = qd5Var.a();
        zb3Var.f("glCreateShader");
        int iIntValue = ((Number) objA).intValue();
        if (iIntValue == 0) {
            throw new q72("glCreateShader failed");
        }
        pd1 pd1Var = new pd1(iIntValue, str);
        zb3Var.e();
        pd1Var.a();
        zb3Var.f("glShaderSource");
        t35 t35Var = new t35(iIntValue);
        zb3Var.e();
        t35Var.a();
        zb3Var.f("glCompileShader");
        int[] iArr = new int[1];
        tt0 tt0Var = new tt0(iIntValue, iArr);
        zb3Var.e();
        tt0Var.a();
        zb3Var.f("glGetShaderiv");
        if (iArr[0] != 0) {
            this.c = iIntValue;
            return;
        }
        String strConcat = "Failed to compile shader: ".concat(zb3Var.a(iIntValue));
        tx5 tx5Var = new tx5(iIntValue);
        zb3Var.e();
        tx5Var.a();
        zb3Var.f("glDeleteShader");
        throw new q72(strConcat);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws q72 {
        if (this.d.compareAndSet(false, true)) {
            zb3 zb3Var = this.a;
            int i = this.c;
            zb3Var.getClass();
            tx5 tx5Var = new tx5(i);
            zb3Var.e();
            tx5Var.a();
            zb3Var.f("glDeleteShader");
        }
    }

    public final void finalize() {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shader{id=");
        sb.append(this.c);
        sb.append(", type=");
        return uh0.a(sb, this.b, '}');
    }
}
