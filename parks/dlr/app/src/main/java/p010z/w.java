package p010z;

import a0.a0;
import a0.c0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "splinePositions", "splineTimes", "", "nbSamples", "", "b", "([F[FI)V", "T", "Lx3/d;", "density", "La0/a0;", "c", "(Lx3/d;)La0/a0;", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(float[] fArr, float[] fArr2, int i6) {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15 = 0.0f;
        int i7 = 0;
        float f16 = 0.0f;
        while (true) {
            float f17 = 1.0f;
            if (i7 >= i6) {
                fArr2[i6] = 1.0f;
                fArr[i6] = 1.0f;
                return;
            }
            float f18 = i7 / i6;
            float f19 = 1.0f;
            while (true) {
                f6 = ((f19 - f15) / 2.0f) + f15;
                f7 = f17 - f6;
                f8 = f6 * 3.0f * f7;
                f9 = f6 * f6 * f6;
                float f20 = (((f7 * 0.175f) + (f6 * 0.35000002f)) * f8) + f9;
                f10 = f17;
                if (Math.abs(f20 - f18) < 1.0E-5d) {
                    break;
                }
                if (f20 > f18) {
                    f19 = f6;
                } else {
                    f15 = f6;
                }
                f17 = f10;
            }
            float f21 = 0.5f;
            fArr[i7] = (f8 * ((f7 * 0.5f) + f6)) + f9;
            float f22 = f10;
            while (true) {
                f11 = ((f22 - f16) / 2.0f) + f16;
                f12 = f10 - f11;
                f13 = f11 * 3.0f * f12;
                f14 = f11 * f11 * f11;
                float f23 = (((f12 * f21) + f11) * f13) + f14;
                float f24 = f18;
                if (Math.abs(f23 - f18) >= 1.0E-5d) {
                    if (f23 > f24) {
                        f22 = f11;
                    } else {
                        f16 = f11;
                    }
                    f18 = f24;
                    f21 = 0.5f;
                }
            }
            fArr2[i7] = (f13 * ((f12 * 0.175f) + (f11 * 0.35000002f))) + f14;
            i7++;
        }
    }

    @NotNull
    public static final <T> a0<T> c(@NotNull d dVar) {
        return c0.d(new x(dVar));
    }
}
