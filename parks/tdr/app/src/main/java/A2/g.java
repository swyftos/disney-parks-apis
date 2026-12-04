package A2;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p082q2.k;
import p106v2.l;

/* JADX INFO: compiled from: MiscUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static PointF f85a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static double b(double d5, double d6, double d7) {
        return Math.max(d6, Math.min(d7, d5));
    }

    public static float c(float f5, float f6, float f7) {
        return Math.max(f6, Math.min(f7, f5));
    }

    public static int d(int i5, int i6, int i7) {
        return Math.max(i6, Math.min(i7, i5));
    }

    public static boolean e(float f5, float f6, float f7) {
        return f5 >= f6 && f5 <= f7;
    }

    private static int f(int i5, int i6) {
        int i7 = i5 / i6;
        return (((i5 ^ i6) >= 0) || i5 % i6 == 0) ? i7 : i7 - 1;
    }

    static int g(float f5, float f6) {
        return h((int) f5, (int) f6);
    }

    private static int h(int i5, int i6) {
        return i5 - (i6 * f(i5, i6));
    }

    public static void i(l lVar, Path path) {
        Path path2;
        path.reset();
        PointF pointFB = lVar.b();
        path.moveTo(pointFB.x, pointFB.y);
        f85a.set(pointFB.x, pointFB.y);
        int i5 = 0;
        while (i5 < lVar.a().size()) {
            p097t2.a aVar = lVar.a().get(i5);
            PointF pointFA = aVar.a();
            PointF pointFB2 = aVar.b();
            PointF pointFC = aVar.c();
            if (pointFA.equals(f85a) && pointFB2.equals(pointFC)) {
                path.lineTo(pointFC.x, pointFC.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFA.x, pointFA.y, pointFB2.x, pointFB2.y, pointFC.x, pointFC.y);
            }
            f85a.set(pointFC.x, pointFC.y);
            i5++;
            path = path2;
        }
        Path path3 = path;
        if (lVar.d()) {
            path3.close();
        }
    }

    public static double j(double d5, double d6, double d7) {
        return d5 + (d7 * (d6 - d5));
    }

    public static float k(float f5, float f6, float f7) {
        return f5 + (f7 * (f6 - f5));
    }

    public static int l(int i5, int i6, float f5) {
        return (int) (i5 + (f5 * (i6 - i5)));
    }

    public static void m(p097t2.e eVar, int i5, List<p097t2.e> list, p097t2.e eVar2, k kVar) {
        if (eVar.c(kVar.getName(), i5)) {
            list.add(eVar2.a(kVar.getName()).i(kVar));
        }
    }
}
