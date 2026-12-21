package p287w;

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
import p300x.k0;
import p313y.f;
import p313y.q;

/* JADX INFO: renamed from: w.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Image2JpegBytes.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5434w implements A<a, B<byte[]>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f57881a;

    /* JADX INFO: renamed from: w.w$a */
    /* JADX INFO: compiled from: Image2JpegBytes.java */
    static abstract class a {
        a() {
        }

        static a c(B<n> b10, int i10) {
            return new C5415c(b10, i10);
        }

        abstract int a();

        abstract B<n> b();
    }

    C5434w(k0 k0Var) {
        this.f57881a = new d(k0Var);
    }

    private static f b(byte[] bArr) throws ImageCaptureException {
        try {
            return f.h(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    private B<byte[]> c(a aVar, int i10) {
        B<n> b10 = aVar.b();
        byte[] bArrA = this.f57881a.a(b10.c());
        f fVarD = b10.d();
        Objects.requireNonNull(fVarD);
        return B.m(bArrA, fVarD, i10, b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }

    private B<byte[]> d(a aVar) throws ImageCaptureException {
        B<n> b10 = aVar.b();
        n nVarC = b10.c();
        Rect rectB = b10.b();
        try {
            byte[] bArrK = ImageUtil.k(nVarC, rectB, aVar.a(), b10.f());
            return B.m(bArrK, b(bArrK), 256, new Size(rectB.width(), rectB.height()), new Rect(0, 0, rectB.width(), rectB.height()), b10.f(), q.t(b10.g(), rectB), b10.a());
        } catch (ImageUtil.CodecFailedException e10) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e10);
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
