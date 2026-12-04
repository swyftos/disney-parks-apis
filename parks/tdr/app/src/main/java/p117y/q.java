package p117y;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import p062m0.h;

/* JADX INFO: compiled from: TransformUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f21463a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    public static float a(float f5, float f6, float f7, float f8) {
        float f9 = (f5 * f7) + (f6 * f8);
        float f10 = (f5 * f8) - (f6 * f7);
        double dSqrt = Math.sqrt((f5 * f5) + (f6 * f6)) * Math.sqrt((f7 * f7) + (f8 * f8));
        return (float) Math.toDegrees(Math.atan2(((double) f10) / dSqrt, ((double) f9) / dSqrt));
    }

    public static Matrix b(Rect rect) {
        return c(new RectF(rect));
    }

    public static Matrix c(RectF rectF) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(f21463a, rectF, Matrix.ScaleToFit.FILL);
        return matrix;
    }

    public static Matrix d(RectF rectF, RectF rectF2, int i5) {
        return e(rectF, rectF2, i5, false);
    }

    public static Matrix e(RectF rectF, RectF rectF2, int i5, boolean z4) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, f21463a, Matrix.ScaleToFit.FILL);
        matrix.postRotate(i5);
        if (z4) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postConcat(c(rectF2));
        return matrix;
    }

    public static Size f(Rect rect, int i5) {
        return o(m(rect), i5);
    }

    public static int g(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return u((int) Math.round(Math.atan2(fArr[3], fArr[0]) * 57.29577951308232d));
    }

    public static boolean h(Rect rect, Size size) {
        return (rect.left == 0 && rect.top == 0 && rect.width() == size.getWidth() && rect.height() == size.getHeight()) ? false : true;
    }

    public static boolean i(int i5) {
        if (i5 == 90 || i5 == 270) {
            return true;
        }
        if (i5 == 0 || i5 == 180) {
            return false;
        }
        throw new IllegalArgumentException("Invalid rotation degrees: " + i5);
    }

    public static boolean j(Size size, Size size2) {
        return k(size, false, size2, false);
    }

    public static boolean k(Size size, boolean z4, Size size2, boolean z5) {
        float width;
        float width2;
        float width3;
        float f5;
        if (z4) {
            width = size.getWidth() / size.getHeight();
            width2 = width;
        } else {
            width = (size.getWidth() + 1.0f) / (size.getHeight() - 1.0f);
            width2 = (size.getWidth() - 1.0f) / (size.getHeight() + 1.0f);
        }
        if (z5) {
            width3 = size2.getWidth() / size2.getHeight();
            f5 = width3;
        } else {
            float width4 = (size2.getWidth() + 1.0f) / (size2.getHeight() - 1.0f);
            width3 = (size2.getWidth() - 1.0f) / (size2.getHeight() + 1.0f);
            f5 = width4;
        }
        return width >= width3 && f5 >= width2;
    }

    public static boolean l(Matrix matrix) {
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        return a(fArr[0], fArr[1], fArr[2], fArr[3]) > 0.0f;
    }

    public static Size m(Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    public static Size n(Size size) {
        return new Size(size.getHeight(), size.getWidth());
    }

    public static Size o(Size size, int i5) {
        h.b(i5 % 90 == 0, "Invalid rotation degrees: " + i5);
        return i(u(i5)) ? n(size) : size;
    }

    public static Rect p(Size size) {
        return q(size, 0, 0);
    }

    public static Rect q(Size size, int i5, int i6) {
        return new Rect(i5, i6, size.getWidth() + i5, size.getHeight() + i6);
    }

    public static RectF r(Size size) {
        return s(size, 0, 0);
    }

    public static RectF s(Size size, int i5, int i6) {
        return new RectF(i5, i6, i5 + size.getWidth(), i6 + size.getHeight());
    }

    public static Matrix t(Matrix matrix, Rect rect) {
        Matrix matrix2 = new Matrix(matrix);
        matrix2.postTranslate(-rect.left, -rect.top);
        return matrix2;
    }

    public static int u(int i5) {
        return ((i5 % 360) + 360) % 360;
    }
}
