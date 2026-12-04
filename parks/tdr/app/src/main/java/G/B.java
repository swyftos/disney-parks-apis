package G;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.utils.ImageUtil;

/* JADX INFO: compiled from: Packet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class B<T> {
    public static B<Bitmap> j(Bitmap bitmap, p117y.f fVar, Rect rect, int i5, Matrix matrix, p112x.r rVar) {
        return new C0345b(bitmap, fVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i5, matrix, rVar);
    }

    public static B<androidx.camera.core.n> k(androidx.camera.core.n nVar, p117y.f fVar, Rect rect, int i5, Matrix matrix, p112x.r rVar) {
        return l(nVar, fVar, new Size(nVar.j(), nVar.g()), rect, i5, matrix, rVar);
    }

    public static B<androidx.camera.core.n> l(androidx.camera.core.n nVar, p117y.f fVar, Size size, Rect rect, int i5, Matrix matrix, p112x.r rVar) {
        if (ImageUtil.h(nVar.e())) {
            p062m0.h.h(fVar, "JPEG image must have Exif.");
        }
        return new C0345b(nVar, fVar, nVar.e(), size, rect, i5, matrix, rVar);
    }

    public static B<byte[]> m(byte[] bArr, p117y.f fVar, int i5, Size size, Rect rect, int i6, Matrix matrix, p112x.r rVar) {
        return new C0345b(bArr, fVar, i5, size, rect, i6, matrix, rVar);
    }

    public abstract p112x.r a();

    public abstract Rect b();

    public abstract T c();

    public abstract p117y.f d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();

    public boolean i() {
        return p117y.q.h(b(), h());
    }
}
