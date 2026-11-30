package com.snap.camerakit.internal;

import android.opengl.Matrix;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f55 implements Cloneable {
    public final vy2 a;
    public final float[] b;

    public f55(int i, float[] fArr) {
        vy2 vy2Var = new vy2();
        if ((i & 2) != 0) {
            fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
        }
        vc0.j(fArr, "floats");
        this.a = vy2Var;
        this.b = fArr;
        if (fArr.length != 16) {
            throw new IllegalArgumentException("Expecting 16 element float array");
        }
    }

    public static f55 b(f55 f55Var, float f) {
        f55Var.getClass();
        float[] fArrB = se.b();
        try {
            f55Var.a.getClass();
            Matrix.setRotateM(fArrB, 0, f, 0.0f, 0.0f, -1.0f);
            f55Var.d(fArrB);
            return f55Var;
        } finally {
            se.a(fArrB);
        }
    }

    public static void c(f55 f55Var) {
        f55Var.getClass();
        float[] fArrB = se.b();
        try {
            f55Var.a.getClass();
            Matrix.setRotateM(fArrB, 0, 180.0f, 0.0f, 1.0f, 0.0f);
            f55Var.d(fArrB);
        } finally {
            se.a(fArrB);
        }
    }

    public final f55 a(float f, float f2) {
        float[] fArrB = se.b();
        try {
            this.a.getClass();
            Matrix.setIdentityM(fArrB, 0);
            this.a.getClass();
            Matrix.translateM(fArrB, 0, f, f2, 0.0f);
            d(fArrB);
            return this;
        } finally {
            se.a(fArrB);
        }
    }

    public final Object clone() {
        return new f55(1, (float[]) this.b.clone());
    }

    public final void d(float[] fArr) {
        float[] fArr2 = this.b;
        x4.i iVar = se.a;
        vc0.j(fArr2, "floatArray");
        float[] fArrB = se.b();
        System.arraycopy(fArr2, 0, fArrB, 0, fArr2.length);
        try {
            vy2 vy2Var = this.a;
            float[] fArr3 = this.b;
            vc0.d(fArr);
            vy2Var.getClass();
            vc0.j(fArr3, "result");
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArrB, 0);
        } finally {
            se.a(fArrB);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f55) {
            return Arrays.equals(this.b, ((f55) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            sb.append(i + ": " + this.b[i]);
            if (i % 4 == 3) {
                sb.append('\n');
            } else {
                sb.append(", ");
            }
        }
        String string = sb.toString();
        vc0.i(string, "sb.toString()");
        return string;
    }
}
