package N6;

import H6.InterfaceC0188h;
import N4.G5;
import N4.I5;
import O6.c;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C0819m;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a implements InterfaceC0188h {
    private volatile Bitmap a;
    private volatile ByteBuffer b;
    private volatile b c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final Matrix h;

    private a(Bitmap bitmap, int i) {
        this.a = (Bitmap) C0819m.l(bitmap);
        this.d = bitmap.getWidth();
        this.e = bitmap.getHeight();
        k(i);
        this.f = i;
        this.g = -1;
        this.h = null;
    }

    public static a a(Image image, int i) {
        return l(image, i, null);
    }

    private static int k(int i) {
        boolean z = true;
        if (i != 0 && i != 90 && i != 180) {
            if (i == 270) {
                i = 270;
            } else {
                z = false;
            }
        }
        C0819m.b(z, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i;
    }

    private static a l(Image image, int i, Matrix matrix) {
        Image image2;
        int i2;
        int iLimit;
        a aVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0819m.m(image, "Please provide a valid image");
        k(i);
        boolean z = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z = false;
        }
        C0819m.b(z, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            image2 = image;
            i2 = i;
            aVar = new a(c.d().b(image, i), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            image2 = image;
            i2 = i;
            a aVar2 = new a(image2, image.getWidth(), image.getHeight(), i2, matrix);
            iLimit = (image2.getPlanes()[0].getBuffer().limit() * 3) / 2;
            aVar = aVar2;
        }
        m(image2.getFormat(), 5, jElapsedRealtime, image2.getHeight(), image2.getWidth(), iLimit, i2);
        return aVar;
    }

    private static void m(int i, int i2, long j, int i3, int i4, int i9, int i10) {
        I5.a(G5.b("vision-common"), i, i2, j, i3, i4, i9, i10);
    }

    public Bitmap b() {
        return this.a;
    }

    public ByteBuffer c() {
        return this.b;
    }

    public Matrix d() {
        return this.h;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.e;
    }

    public Image g() {
        if (this.c == null) {
            return null;
        }
        return this.c.a();
    }

    public Image.Plane[] h() {
        if (this.c == null) {
            return null;
        }
        return this.c.b();
    }

    public int i() {
        return this.f;
    }

    public int j() {
        return this.d;
    }

    private a(Image image, int i, int i2, int i3, Matrix matrix) {
        C0819m.l(image);
        this.c = new b(image);
        this.d = i;
        this.e = i2;
        k(i3);
        this.f = i3;
        this.g = 35;
        this.h = matrix;
    }
}
