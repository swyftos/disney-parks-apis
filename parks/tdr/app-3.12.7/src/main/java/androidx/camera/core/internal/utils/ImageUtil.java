package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.n;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import p146l0.h;
import p313y.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class ImageUtil {

    public static final class CodecFailedException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f16950a;

        public enum a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        CodecFailedException(String str, a aVar) {
            super(str);
            this.f16950a = aVar;
        }
    }

    public static Bitmap a(n nVar) {
        int iE = nVar.e();
        if (iE == 1) {
            return d(nVar);
        }
        if (iE == 35) {
            return ImageProcessingUtil.f(nVar);
        }
        if (iE == 256 || iE == 4101) {
            return b(nVar);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + nVar.e() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
    }

    private static Bitmap b(n nVar) {
        byte[] bArrI = i(nVar);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrI, 0, bArrI.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static Bitmap c(n.a[] aVarArr, int i10, int i11) {
        h.b(aVarArr.length == 1, "Expect a single plane");
        h.b(aVarArr[0].c() == 4, "Expect pixelStride=4");
        h.b(aVarArr[0].a() == i10 * 4, "Expect rowStride=width*4");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        aVarArr[0].b().rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, aVarArr[0].b(), aVarArr[0].a());
        return bitmapCreateBitmap;
    }

    private static Bitmap d(n nVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nVar.j(), nVar.g(), Bitmap.Config.ARGB_8888);
        nVar.j0()[0].b().rewind();
        ImageProcessingUtil.j(bitmapCreateBitmap, nVar.j0()[0].b(), nVar.j0()[0].a());
        return bitmapCreateBitmap;
    }

    public static ByteBuffer e(Bitmap bitmap) {
        h.b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.i(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    public static Rational f(int i10, Rational rational) {
        return (i10 == 90 || i10 == 270) ? g(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    private static Rational g(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean h(int i10) {
        return i10 == 256 || i10 == 4101;
    }

    public static byte[] i(n nVar) {
        if (!h(nVar.e())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + nVar.e());
        }
        ByteBuffer byteBufferB = nVar.j0()[0].b();
        byte[] bArr = new byte[byteBufferB.capacity()];
        byteBufferB.rewind();
        byteBufferB.get(bArr);
        return bArr;
    }

    public static Bitmap j(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static byte[] k(n nVar, Rect rect, int i10, int i11) throws CodecFailedException {
        if (nVar.e() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + nVar.e());
        }
        YuvImage yuvImage = new YuvImage(l(nVar), 17, nVar.j(), nVar.g(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        i iVar = new i(byteArrayOutputStream, p313y.h.b(nVar, i11));
        if (rect == null) {
            rect = new Rect(0, 0, nVar.j(), nVar.g());
        }
        if (yuvImage.compressToJpeg(rect, i10, iVar)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.a.ENCODE_FAILED);
    }

    public static byte[] l(n nVar) {
        n.a aVar = nVar.j0()[0];
        n.a aVar2 = nVar.j0()[1];
        n.a aVar3 = nVar.j0()[2];
        ByteBuffer byteBufferB = aVar.b();
        ByteBuffer byteBufferB2 = aVar2.b();
        ByteBuffer byteBufferB3 = aVar3.b();
        byteBufferB.rewind();
        byteBufferB2.rewind();
        byteBufferB3.rewind();
        int iRemaining = byteBufferB.remaining();
        byte[] bArr = new byte[((nVar.j() * nVar.g()) / 2) + iRemaining];
        int iJ = 0;
        for (int i10 = 0; i10 < nVar.g(); i10++) {
            byteBufferB.get(bArr, iJ, nVar.j());
            iJ += nVar.j();
            byteBufferB.position(Math.min(iRemaining, (byteBufferB.position() - nVar.j()) + aVar.a()));
        }
        int iG = nVar.g() / 2;
        int iJ2 = nVar.j() / 2;
        int iA = aVar3.a();
        int iA2 = aVar2.a();
        int iC = aVar3.c();
        int iC2 = aVar2.c();
        byte[] bArr2 = new byte[iA];
        byte[] bArr3 = new byte[iA2];
        for (int i11 = 0; i11 < iG; i11++) {
            byteBufferB3.get(bArr2, 0, Math.min(iA, byteBufferB3.remaining()));
            byteBufferB2.get(bArr3, 0, Math.min(iA2, byteBufferB2.remaining()));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < iJ2; i14++) {
                int i15 = iJ + 1;
                bArr[iJ] = bArr2[i12];
                iJ += 2;
                bArr[i15] = bArr3[i13];
                i12 += iC;
                i13 += iC2;
            }
        }
        return bArr;
    }
}
