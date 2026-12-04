package B;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.utils.ImageUtil;
import java.util.HashMap;
import java.util.Map;
import p098u.o0;

/* JADX INFO: compiled from: ViewPorts.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m {
    public static Map<o0, Rect> a(Rect rect, boolean z4, Rational rational, int i5, int i6, int i7, Map<o0, x> map) {
        p062m0.h.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF2 = new RectF(rect);
        for (Map.Entry<o0, x> entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF3 = new RectF(0.0f, 0.0f, entry.getValue().e().getWidth(), entry.getValue().e().getHeight());
            matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
            map2.put(entry.getKey(), matrix);
            RectF rectF4 = new RectF();
            matrix.mapRect(rectF4, rectF3);
            rectF2.intersect(rectF4);
        }
        RectF rectFG = g(rectF2, ImageUtil.f(i5, rational), i6, z4, i7, i5);
        HashMap map3 = new HashMap();
        RectF rectF5 = new RectF();
        Matrix matrix2 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix2);
            matrix2.mapRect(rectF5, rectFG);
            Rect rect2 = new Rect();
            rectF5.round(rect2);
            map3.put((o0) entry2.getKey(), rect2);
        }
        return map3;
    }

    private static RectF b(boolean z4, int i5, RectF rectF, RectF rectF2) {
        boolean z5 = false;
        boolean z6 = i5 == 0 && !z4;
        boolean z7 = i5 == 90 && z4;
        if (z6 || z7) {
            return rectF2;
        }
        boolean z8 = i5 == 0 && z4;
        boolean z9 = i5 == 270 && !z4;
        if (z8 || z9) {
            return c(rectF2, rectF.centerX());
        }
        boolean z10 = i5 == 90 && !z4;
        boolean z11 = i5 == 180 && z4;
        if (z10 || z11) {
            return d(rectF2, rectF.centerY());
        }
        boolean z12 = i5 == 180 && !z4;
        if (i5 == 270 && z4) {
            z5 = true;
        }
        if (z12 || z5) {
            return c(d(rectF2, rectF.centerY()), rectF.centerX());
        }
        throw new IllegalArgumentException("Invalid argument: mirrored " + z4 + " rotation " + i5);
    }

    private static RectF c(RectF rectF, float f5) {
        return new RectF(e(rectF.right, f5), rectF.top, e(rectF.left, f5), rectF.bottom);
    }

    private static RectF d(RectF rectF, float f5) {
        return new RectF(rectF.left, f(rectF.bottom, f5), rectF.right, f(rectF.top, f5));
    }

    private static float e(float f5, float f6) {
        return (f6 + f6) - f5;
    }

    private static float f(float f5, float f6) {
        return (f6 + f6) - f5;
    }

    @SuppressLint({"SwitchIntDef"})
    public static RectF g(RectF rectF, Rational rational, int i5, boolean z4, int i6, int i7) {
        if (i5 == 3) {
            return rectF;
        }
        Matrix matrix = new Matrix();
        RectF rectF2 = new RectF(0.0f, 0.0f, rational.getNumerator(), rational.getDenominator());
        if (i5 == 0) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.START);
        } else if (i5 == 1) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.CENTER);
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("Unexpected scale type: " + i5);
            }
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.END);
        }
        RectF rectF3 = new RectF();
        matrix.mapRect(rectF3, rectF2);
        return b(h(z4, i6), i7, rectF, rectF3);
    }

    private static boolean h(boolean z4, int i5) {
        return z4 ^ (i5 == 1);
    }
}
