package p287w;

import G.A;
import G.B;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.camera.core.ImageCaptureException;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
import p313y.f;

/* JADX INFO: renamed from: w.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Bitmap2JpegBytes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C5420h implements A<b, B<byte[]>> {

    /* JADX INFO: renamed from: w.h$a */
    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    private static class a {
        static boolean a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* JADX INFO: renamed from: w.h$b */
    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    static abstract class b {
        b() {
        }

        static b c(B<Bitmap> b10, int i10) {
            return new C5413a(b10, i10);
        }

        abstract int a();

        abstract B<Bitmap> b();
    }

    C5420h() {
    }

    private static int b(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !a.a(bitmap)) ? 256 : 4101;
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<byte[]> apply(b bVar) throws ImageCaptureException {
        B<Bitmap> b10 = bVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b10.c().compress(Bitmap.CompressFormat.JPEG, bVar.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        f fVarD = b10.d();
        Objects.requireNonNull(fVarD);
        return B.m(byteArray, fVarD, b(b10.c()), b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }
}
