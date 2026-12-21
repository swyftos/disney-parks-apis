package G;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.utils.ImageUtil;

/* JADX INFO: compiled from: Packet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class B<T> {
    public static B<Bitmap> j(Bitmap bitmap, p313y.f fVar, Rect rect, int i10, Matrix matrix, p300x.r rVar) {
        return new C0799b(bitmap, fVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, rVar);
    }

    public static B<androidx.camera.core.n> k(androidx.camera.core.n nVar, p313y.f fVar, Rect rect, int i10, Matrix matrix, p300x.r rVar) {
        return l(nVar, fVar, new Size(nVar.j(), nVar.g()), rect, i10, matrix, rVar);
    }

    public static B<androidx.camera.core.n> l(androidx.camera.core.n nVar, p313y.f fVar, Size size, Rect rect, int i10, Matrix matrix, p300x.r rVar) {
        if (ImageUtil.h(nVar.e())) {
            p146l0.h.h(fVar, "JPEG image must have Exif.");
        }
        return new C0799b(nVar, fVar, nVar.e(), size, rect, i10, matrix, rVar);
    }

    public static B<byte[]> m(byte[] bArr, p313y.f fVar, int i10, Size size, Rect rect, int i11, Matrix matrix, p300x.r rVar) {
        return new C0799b(bArr, fVar, i10, size, rect, i11, matrix, rVar);
    }

    public abstract p300x.r a();

    public abstract Rect b();

    public abstract T c();

    public abstract p313y.f d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();

    public boolean i() {
        return p313y.q.h(b(), h());
    }
}
