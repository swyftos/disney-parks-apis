package p287w;

import B.b;
import G.A;
import G.B;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.n;
import java.io.IOException;
import p146l0.h;
import p300x.r;
import p313y.f;
import p313y.q;

/* JADX INFO: compiled from: ProcessingInput2Packet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class F implements A<O.b, B<n>> {
    F() {
    }

    private static B<n> b(P p10, f fVar, n nVar) {
        return B.k(nVar, fVar, p10.b(), p10.f(), p10.g(), d(nVar));
    }

    private static B<n> c(P p10, f fVar, n nVar) {
        Size size = new Size(nVar.j(), nVar.g());
        int iF = p10.f() - fVar.n();
        Size sizeE = e(iF, size);
        Matrix matrixD = q.d(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, sizeE.getWidth(), sizeE.getHeight()), iF);
        return B.l(nVar, fVar, sizeE, f(p10.b(), matrixD), fVar.n(), g(p10.g(), matrixD), d(nVar));
    }

    private static r d(n nVar) {
        return nVar.K0() instanceof b ? ((b) nVar.K0()).e() : r.a.l();
    }

    private static Size e(int i10, Size size) {
        return q.i(q.u(i10)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    private static Rect f(Rect rect, Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    private static Matrix g(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<n> apply(O.b bVar) throws ImageCaptureException {
        f fVarG;
        n nVarA = bVar.a();
        P pB = bVar.b();
        if (ImageUtil.h(nVarA.e())) {
            try {
                fVarG = f.g(nVarA);
                nVarA.j0()[0].b().rewind();
            } catch (IOException e10) {
                throw new ImageCaptureException(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            fVarG = null;
        }
        if (!C5436y.f57883g.b(nVarA)) {
            return b(pB, fVarG, nVarA);
        }
        h.h(fVarG, "JPEG image must have exif.");
        return c(pB, fVarG, nVarA);
    }
}
