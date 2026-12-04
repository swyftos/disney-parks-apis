package p018d1;

import N0.A;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;

/* JADX INFO: compiled from: FrameRotationQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f16785a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f16786b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A<float[]> f16787c = new A<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16788d;

    public static void a(float[] fArr, float[] fArr2) {
        GlUtil.k(fArr);
        float f5 = fArr2[10];
        float f6 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f5 * f5) + (f6 * f6));
        float f7 = fArr2[10];
        fArr[0] = f7 / fSqrt;
        float f8 = fArr2[8];
        fArr[2] = f8 / fSqrt;
        fArr[8] = (-f8) / fSqrt;
        fArr[10] = f7 / fSqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f5 = fArr2[0];
        float f6 = -fArr2[1];
        float f7 = -fArr2[2];
        float length = Matrix.length(f5, f6, f7);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f5 / length, f6 / length, f7 / length);
        } else {
            GlUtil.k(fArr);
        }
    }

    public boolean c(float[] fArr, long j5) {
        float[] fArrJ = this.f16787c.j(j5);
        if (fArrJ == null) {
            return false;
        }
        b(this.f16786b, fArrJ);
        if (!this.f16788d) {
            a(this.f16785a, this.f16786b);
            this.f16788d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f16785a, 0, this.f16786b, 0);
        return true;
    }

    public void d() {
        this.f16787c.c();
        this.f16788d = false;
    }

    public void e(long j5, float[] fArr) {
        this.f16787c.a(j5, fArr);
    }
}
