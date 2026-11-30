package androidx.media3.exoplayer.video.spherical;

import android.opengl.Matrix;
import h6.k0;
import h6.o;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class a {
    private final float[] a = new float[16];
    private final float[] b = new float[16];
    private final k0<float[]> c = new k0<>();
    private boolean d;

    public static void a(float[] fArr, float[] fArr2) {
        o.o(fArr);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float f3 = fArr2[10];
        fArr[0] = f3 / fSqrt;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3 / fSqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = -fArr2[1];
        float f3 = -fArr2[2];
        float length = Matrix.length(f, f2, f3);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
        } else {
            o.o(fArr);
        }
    }

    public boolean c(float[] fArr, long j) {
        float[] fArrJ = this.c.j(j);
        if (fArrJ == null) {
            return false;
        }
        b(this.b, fArrJ);
        if (!this.d) {
            a(this.a, this.b);
            this.d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.a, 0, this.b, 0);
        return true;
    }

    public void d() {
        this.c.c();
        this.d = false;
    }

    public void e(long j, float[] fArr) {
        this.c.a(j, fArr);
    }
}
