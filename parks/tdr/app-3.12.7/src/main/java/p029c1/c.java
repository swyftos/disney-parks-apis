package p029c1;

import M0.A;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;

/* JADX INFO: compiled from: FrameRotationQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f22997a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f22998b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A<float[]> f22999c = new A<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23000d;

    public static void a(float[] fArr, float[] fArr2) {
        GlUtil.k(fArr);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr2[10];
        fArr[0] = f12 / fSqrt;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12 / fSqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            GlUtil.k(fArr);
        }
    }

    public boolean c(float[] fArr, long j10) {
        float[] fArrJ = this.f22999c.j(j10);
        if (fArrJ == null) {
            return false;
        }
        b(this.f22998b, fArrJ);
        if (!this.f23000d) {
            a(this.f22997a, this.f22998b);
            this.f23000d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f22997a, 0, this.f22998b, 0);
        return true;
    }

    public void d() {
        this.f22999c.c();
        this.f23000d = false;
    }

    public void e(long j10, float[] fArr) {
        this.f22999c.a(j10, fArr);
    }
}
