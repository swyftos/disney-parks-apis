package J6;

import D6.InterfaceC0768h;
import K6.c;
import M4.G5;
import M4.I5;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C2608m;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a implements InterfaceC0768h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Bitmap f4270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile ByteBuffer f4271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile b f4272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f4277h;

    private a(Bitmap bitmap, int i10) {
        this.f4270a = (Bitmap) C2608m.l(bitmap);
        this.f4273d = bitmap.getWidth();
        this.f4274e = bitmap.getHeight();
        k(i10);
        this.f4275f = i10;
        this.f4276g = -1;
        this.f4277h = null;
    }

    public static a a(Image image, int i10) {
        return l(image, i10, null);
    }

    private static int k(int i10) {
        boolean z10 = true;
        if (i10 != 0 && i10 != 90 && i10 != 180) {
            if (i10 == 270) {
                i10 = 270;
            } else {
                z10 = false;
            }
        }
        C2608m.b(z10, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i10;
    }

    private static a l(Image image, int i10, Matrix matrix) {
        Image image2;
        int i11;
        int iLimit;
        a aVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2608m.m(image, "Please provide a valid image");
        k(i10);
        boolean z10 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z10 = false;
        }
        C2608m.b(z10, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            image2 = image;
            i11 = i10;
            aVar = new a(c.d().b(image, i10), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            image2 = image;
            i11 = i10;
            a aVar2 = new a(image2, image.getWidth(), image.getHeight(), i11, matrix);
            iLimit = (image2.getPlanes()[0].getBuffer().limit() * 3) / 2;
            aVar = aVar2;
        }
        m(image2.getFormat(), 5, jElapsedRealtime, image2.getHeight(), image2.getWidth(), iLimit, i11);
        return aVar;
    }

    private static void m(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        I5.a(G5.b("vision-common"), i10, i11, j10, i12, i13, i14, i15);
    }

    public Bitmap b() {
        return this.f4270a;
    }

    public ByteBuffer c() {
        return this.f4271b;
    }

    public Matrix d() {
        return this.f4277h;
    }

    public int e() {
        return this.f4276g;
    }

    public int f() {
        return this.f4274e;
    }

    public Image g() {
        if (this.f4272c == null) {
            return null;
        }
        return this.f4272c.a();
    }

    public Image.Plane[] h() {
        if (this.f4272c == null) {
            return null;
        }
        return this.f4272c.b();
    }

    public int i() {
        return this.f4275f;
    }

    public int j() {
        return this.f4273d;
    }

    private a(Image image, int i10, int i11, int i12, Matrix matrix) {
        C2608m.l(image);
        this.f4272c = new b(image);
        this.f4273d = i10;
        this.f4274e = i11;
        k(i12);
        this.f4275f = i12;
        this.f4276g = 35;
        this.f4277h = matrix;
    }
}
