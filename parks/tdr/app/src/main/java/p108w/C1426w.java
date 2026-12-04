package p108w;

import E.d;
import G.A;
import G.B;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;
import p112x.k0;
import p117y.f;
import p117y.q;

/* JADX INFO: renamed from: w.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Image2JpegBytes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1426w implements A<a, B<byte[]>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f20566a;

    /* JADX INFO: renamed from: w.w$a */
    /* JADX INFO: compiled from: Image2JpegBytes.java */
    static abstract class a {
        a() {
        }

        static a c(B<n> b5, int i5) {
            return new C1407c(b5, i5);
        }

        abstract int a();

        abstract B<n> b();
    }

    C1426w(k0 k0Var) {
        this.f20566a = new d(k0Var);
    }

    private static f b(byte[] bArr) throws ImageCaptureException {
        try {
            return f.h(new ByteArrayInputStream(bArr));
        } catch (IOException e5) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e5);
        }
    }

    private B<byte[]> c(a aVar, int i5) {
        B<n> b5 = aVar.b();
        byte[] bArrA = this.f20566a.a(b5.c());
        f fVarD = b5.d();
        Objects.requireNonNull(fVarD);
        return B.m(bArrA, fVarD, i5, b5.h(), b5.b(), b5.f(), b5.g(), b5.a());
    }

    private B<byte[]> d(a aVar) throws ImageCaptureException {
        B<n> b5 = aVar.b();
        n nVarC = b5.c();
        Rect rectB = b5.b();
        try {
            byte[] bArrK = ImageUtil.k(nVarC, rectB, aVar.a(), b5.f());
            return B.m(bArrK, b(bArrK), 256, new Size(rectB.width(), rectB.height()), new Rect(0, 0, rectB.width(), rectB.height()), b5.f(), q.t(b5.g(), rectB), b5.a());
        } catch (ImageUtil.CodecFailedException e5) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e5);
        }
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<byte[]> apply(a aVar) throws ImageCaptureException {
        B<byte[]> bD;
        try {
            int iE = aVar.b().e();
            if (iE != 35) {
                if (iE != 256 && iE != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                bD = c(aVar, iE);
            } else {
                bD = d(aVar);
            }
            aVar.b().c().close();
            return bD;
        } catch (Throwable th) {
            aVar.b().c().close();
            throw th;
        }
    }
}
