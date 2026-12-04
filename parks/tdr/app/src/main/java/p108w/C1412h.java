package p108w;

import G.A;
import G.B;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.camera.core.ImageCaptureException;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
import p117y.f;

/* JADX INFO: renamed from: w.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Bitmap2JpegBytes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1412h implements A<b, B<byte[]>> {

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

        static b c(B<Bitmap> b5, int i5) {
            return new C1405a(b5, i5);
        }

        abstract int a();

        abstract B<Bitmap> b();
    }

    C1412h() {
    }

    private static int b(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !a.a(bitmap)) ? 256 : 4101;
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<byte[]> apply(b bVar) throws ImageCaptureException {
        B<Bitmap> b5 = bVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b5.c().compress(Bitmap.CompressFormat.JPEG, bVar.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        f fVarD = b5.d();
        Objects.requireNonNull(fVarD);
        return B.m(byteArray, fVarD, b(b5.c()), b5.h(), b5.b(), b5.f(), b5.g(), b5.a());
    }
}
