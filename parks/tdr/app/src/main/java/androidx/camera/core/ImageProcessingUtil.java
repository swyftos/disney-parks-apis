package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Locale;
import p098u.O;
import p112x.S;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f7309a;

    enum a {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static /* synthetic */ void a(n nVar, n nVar2, n nVar3) {
        if (nVar == null || nVar2 == null) {
            return;
        }
        nVar2.close();
    }

    public static /* synthetic */ void b(n nVar, n nVar2, n nVar3) {
        if (nVar == null || nVar2 == null) {
            return;
        }
        nVar2.close();
    }

    public static boolean c(n nVar) {
        if (!l(nVar)) {
            O.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (d(nVar) != a.ERROR_CONVERSION) {
            return true;
        }
        O.c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    private static a d(n nVar) {
        int iJ = nVar.j();
        int iG = nVar.g();
        int iA = nVar.g0()[0].a();
        int iA2 = nVar.g0()[1].a();
        int iA3 = nVar.g0()[2].a();
        int iC = nVar.g0()[0].c();
        int iC2 = nVar.g0()[1].c();
        return nativeShiftPixel(nVar.g0()[0].b(), iA, nVar.g0()[1].b(), iA2, nVar.g0()[2].b(), iA3, iC, iC2, iJ, iG, iC, iC2, iC2) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static n e(S s5, byte[] bArr) {
        p062m0.h.a(s5.d() == 256);
        p062m0.h.g(bArr);
        Surface surfaceA = s5.a();
        p062m0.h.g(surfaceA);
        if (nativeWriteJpegToSurface(bArr, surfaceA) != 0) {
            O.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        n nVarC = s5.c();
        if (nVarC == null) {
            O.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return nVarC;
    }

    public static Bitmap f(n nVar) {
        if (nVar.e() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int iJ = nVar.j();
        int iG = nVar.g();
        int iA = nVar.g0()[0].a();
        int iA2 = nVar.g0()[1].a();
        int iA3 = nVar.g0()[2].a();
        int iC = nVar.g0()[0].c();
        int iC2 = nVar.g0()[1].c();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nVar.j(), nVar.g(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(nVar.g0()[0].b(), iA, nVar.g0()[1].b(), iA2, nVar.g0()[2].b(), iA3, iC, iC2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), iJ, iG) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static n g(final n nVar, S s5, ByteBuffer byteBuffer, int i5, boolean z4) {
        if (!l(nVar)) {
            O.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!k(i5)) {
            O.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (h(nVar, s5.a(), byteBuffer, i5, z4) == a.ERROR_CONVERSION) {
            O.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            O.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f7309a)));
            f7309a++;
        }
        final n nVarC = s5.c();
        if (nVarC == null) {
            O.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        s sVar = new s(nVarC);
        sVar.a(new e.a() { // from class: u.I
            @Override // androidx.camera.core.e.a
            public final void b(n nVar2) {
                ImageProcessingUtil.b(nVarC, nVar, nVar2);
            }
        });
        return sVar;
    }

    private static a h(n nVar, Surface surface, ByteBuffer byteBuffer, int i5, boolean z4) {
        int iJ = nVar.j();
        int iG = nVar.g();
        int iA = nVar.g0()[0].a();
        int iA2 = nVar.g0()[1].a();
        int iA3 = nVar.g0()[2].a();
        int iC = nVar.g0()[0].c();
        int iC2 = nVar.g0()[1].c();
        return nativeConvertAndroid420ToABGR(nVar.g0()[0].b(), iA, nVar.g0()[1].b(), iA2, nVar.g0()[2].b(), iA3, iC, iC2, surface, byteBuffer, iJ, iG, z4 ? iC : 0, z4 ? iC2 : 0, z4 ? iC2 : 0, i5) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static void i(Bitmap bitmap, ByteBuffer byteBuffer, int i5) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i5, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void j(Bitmap bitmap, ByteBuffer byteBuffer, int i5) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i5, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    private static boolean k(int i5) {
        return i5 == 0 || i5 == 90 || i5 == 180 || i5 == 270;
    }

    private static boolean l(n nVar) {
        return nVar.e() == 35 && nVar.g0().length == 3;
    }

    public static n m(n nVar, S s5, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i5) {
        final n nVar2;
        a aVarN;
        if (!l(nVar)) {
            O.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!k(i5)) {
            O.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        a aVar = a.ERROR_CONVERSION;
        if (i5 > 0) {
            nVar2 = nVar;
            aVarN = n(nVar2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i5);
        } else {
            nVar2 = nVar;
            aVarN = aVar;
        }
        if (aVarN == aVar) {
            O.c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final n nVarC = s5.c();
        if (nVarC == null) {
            O.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        s sVar = new s(nVarC);
        sVar.a(new e.a() { // from class: u.J
            @Override // androidx.camera.core.e.a
            public final void b(n nVar3) {
                ImageProcessingUtil.a(nVarC, nVar2, nVar3);
            }
        });
        return sVar;
    }

    private static a n(n nVar, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i5) {
        int iJ = nVar.j();
        int iG = nVar.g();
        int iA = nVar.g0()[0].a();
        int iA2 = nVar.g0()[1].a();
        int iA3 = nVar.g0()[2].a();
        int iC = nVar.g0()[1].c();
        Image imageB = C.a.b(imageWriter);
        if (imageB == null) {
            return a.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(nVar.g0()[0].b(), iA, nVar.g0()[1].b(), iA2, nVar.g0()[2].b(), iA3, iC, imageB.getPlanes()[0].getBuffer(), imageB.getPlanes()[0].getRowStride(), imageB.getPlanes()[0].getPixelStride(), imageB.getPlanes()[1].getBuffer(), imageB.getPlanes()[1].getRowStride(), imageB.getPlanes()[1].getPixelStride(), imageB.getPlanes()[2].getBuffer(), imageB.getPlanes()[2].getRowStride(), imageB.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, iJ, iG, i5) != 0) {
            return a.ERROR_CONVERSION;
        }
        C.a.d(imageWriter, imageB);
        return a.SUCCESS;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, int i9, Surface surface, ByteBuffer byteBuffer4, int i10, int i11, int i12, int i13, int i14, int i15);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, int i9, Bitmap bitmap, int i10, int i11, int i12);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i5, int i6, int i7, int i8, boolean z4);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, ByteBuffer byteBuffer4, int i9, int i10, ByteBuffer byteBuffer5, int i11, int i12, ByteBuffer byteBuffer6, int i13, int i14, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i15, int i16, int i17);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i5, ByteBuffer byteBuffer2, int i6, ByteBuffer byteBuffer3, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    public static boolean o(Surface surface, byte[] bArr) {
        p062m0.h.g(bArr);
        p062m0.h.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        O.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}
