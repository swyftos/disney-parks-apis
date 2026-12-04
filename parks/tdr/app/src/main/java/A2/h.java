package A2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p082q2.s;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<PathMeasure> f86a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<Path> f87b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<Path> f88c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<float[]> f89d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f90e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static float f91f = -1.0f;

    /* JADX INFO: compiled from: Utils.java */
    class a extends ThreadLocal<PathMeasure> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    class b extends ThreadLocal<Path> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    class c extends ThreadLocal<Path> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    class d extends ThreadLocal<float[]> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    public static void a(Path path, float f5, float f6, float f7) {
        p072o2.c.a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f86a.get();
        Path path2 = f87b.get();
        Path path3 = f88c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f5 == 1.0f && f6 == 0.0f) {
            p072o2.c.b("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f6 - f5) - 1.0f) < 0.01d) {
            p072o2.c.b("applyTrimPathIfNeeded");
            return;
        }
        float f8 = f5 * length;
        float f9 = f6 * length;
        float f10 = f7 * length;
        float fMin = Math.min(f8, f9) + f10;
        float fMax = Math.max(f8, f9) + f10;
        if (fMin >= length && fMax >= length) {
            fMin = g.g(fMin, length);
            fMax = g.g(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = g.g(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = g.g(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            p072o2.c.b("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        p072o2.c.b("applyTrimPathIfNeeded");
    }

    public static void b(Path path, s sVar) {
        if (sVar == null || sVar.j()) {
            return;
        }
        a(path, ((p087r2.c) sVar.h()).p() / 100.0f, ((p087r2.c) sVar.d()).p() / 100.0f, ((p087r2.c) sVar.f()).p() / 360.0f);
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e5) {
                throw e5;
            } catch (Exception unused) {
            }
        }
    }

    public static Path d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f5 = pointF.x + pointF3.x;
        float f6 = pointF.y + pointF3.y;
        float f7 = pointF2.x;
        float f8 = f7 + pointF4.x;
        float f9 = pointF2.y;
        path.cubicTo(f5, f6, f8, f9 + pointF4.y, f7, f9);
        return path;
    }

    public static float e() {
        if (f91f == -1.0f) {
            f91f = Resources.getSystem().getDisplayMetrics().density;
        }
        return f91f;
    }

    public static float f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static float g(Matrix matrix) {
        float[] fArr = f89d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f5 = f90e;
        fArr[2] = f5;
        fArr[3] = f5;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static boolean h(Matrix matrix) {
        float[] fArr = f89d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static int i(float f5, float f6, float f7, float f8) {
        int i5 = f5 != 0.0f ? (int) (527 * f5) : 17;
        if (f6 != 0.0f) {
            i5 = (int) (i5 * 31 * f6);
        }
        if (f7 != 0.0f) {
            i5 = (int) (i5 * 31 * f7);
        }
        return f8 != 0.0f ? (int) (i5 * 31 * f8) : i5;
    }

    public static boolean j(int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i5 < i8) {
            return false;
        }
        if (i5 > i8) {
            return true;
        }
        if (i6 < i9) {
            return false;
        }
        return i6 > i9 || i7 >= i10;
    }

    public static boolean k(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static Bitmap l(Bitmap bitmap, int i5, int i6) {
        if (bitmap.getWidth() == i5 && bitmap.getHeight() == i6) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i5, i6, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static void m(Canvas canvas, RectF rectF, Paint paint) {
        n(canvas, rectF, paint, 31);
    }

    public static void n(Canvas canvas, RectF rectF, Paint paint, int i5) {
        p072o2.c.a("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        p072o2.c.b("Utils#saveLayer");
    }
}
