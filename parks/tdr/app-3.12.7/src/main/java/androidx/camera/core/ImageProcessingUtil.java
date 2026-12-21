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
import p261u.O;
import p300x.S;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f16661a;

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
        int iA = nVar.j0()[0].a();
        int iA2 = nVar.j0()[1].a();
        int iA3 = nVar.j0()[2].a();
        int iC = nVar.j0()[0].c();
        int iC2 = nVar.j0()[1].c();
        return nativeShiftPixel(nVar.j0()[0].b(), iA, nVar.j0()[1].b(), iA2, nVar.j0()[2].b(), iA3, iC, iC2, iJ, iG, iC, iC2, iC2) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static n e(S s10, byte[] bArr) {
        p146l0.h.a(s10.d() == 256);
        p146l0.h.g(bArr);
        Surface surfaceA = s10.a();
        p146l0.h.g(surfaceA);
        if (nativeWriteJpegToSurface(bArr, surfaceA) != 0) {
            O.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        n nVarC = s10.c();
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
        int iA = nVar.j0()[0].a();
        int iA2 = nVar.j0()[1].a();
        int iA3 = nVar.j0()[2].a();
        int iC = nVar.j0()[0].c();
        int iC2 = nVar.j0()[1].c();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nVar.j(), nVar.g(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(nVar.j0()[0].b(), iA, nVar.j0()[1].b(), iA2, nVar.j0()[2].b(), iA3, iC, iC2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), iJ, iG) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static n g(final n nVar, S s10, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!l(nVar)) {
            O.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!k(i10)) {
            O.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (h(nVar, s10.a(), byteBuffer, i10, z10) == a.ERROR_CONVERSION) {
            O.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            O.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f16661a)));
            f16661a++;
        }
        final n nVarC = s10.c();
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

    private static a h(n nVar, Surface surface, ByteBuffer byteBuffer, int i10, boolean z10) {
        int iJ = nVar.j();
        int iG = nVar.g();
        int iA = nVar.j0()[0].a();
        int iA2 = nVar.j0()[1].a();
        int iA3 = nVar.j0()[2].a();
        int iC = nVar.j0()[0].c();
        int iC2 = nVar.j0()[1].c();
        return nativeConvertAndroid420ToABGR(nVar.j0()[0].b(), iA, nVar.j0()[1].b(), iA2, nVar.j0()[2].b(), iA3, iC, iC2, surface, byteBuffer, iJ, iG, z10 ? iC : 0, z10 ? iC2 : 0, z10 ? iC2 : 0, i10) != 0 ? a.ERROR_CONVERSION : a.SUCCESS;
    }

    public static void i(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void j(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    private static boolean k(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    private static boolean l(n nVar) {
        return nVar.e() == 35 && nVar.j0().length == 3;
    }

    public static n m(n nVar, S s10, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        final n nVar2;
        a aVarN;
        if (!l(nVar)) {
            O.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!k(i10)) {
            O.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        a aVar = a.ERROR_CONVERSION;
        if (i10 > 0) {
            nVar2 = nVar;
            aVarN = n(nVar2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
        } else {
            nVar2 = nVar;
            aVarN = aVar;
        }
        if (aVarN == aVar) {
            O.c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final n nVarC = s10.c();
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

    private static a n(n nVar, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int iJ = nVar.j();
        int iG = nVar.g();
        int iA = nVar.j0()[0].a();
        int iA2 = nVar.j0()[1].a();
        int iA3 = nVar.j0()[2].a();
        int iC = nVar.j0()[1].c();
        Image imageB = C.a.b(imageWriter);
        if (imageB == null) {
            return a.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(nVar.j0()[0].b(), iA, nVar.j0()[1].b(), iA2, nVar.j0()[2].b(), iA3, iC, imageB.getPlanes()[0].getBuffer(), imageB.getPlanes()[0].getRowStride(), imageB.getPlanes()[0].getPixelStride(), imageB.getPlanes()[1].getBuffer(), imageB.getPlanes()[1].getRowStride(), imageB.getPlanes()[1].getPixelStride(), imageB.getPlanes()[2].getBuffer(), imageB.getPlanes()[2].getRowStride(), imageB.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, iJ, iG, i10) != 0) {
            return a.ERROR_CONVERSION;
        }
        C.a.d(imageWriter, imageB);
        return a.SUCCESS;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    public static boolean o(Surface surface, byte[] bArr) {
        p146l0.h.g(bArr);
        p146l0.h.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        O.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}
