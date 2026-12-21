package p277v2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p173n2.j;
import p212q2.a;
import p212q2.p;
import p329z2.h;

/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Rect f57231A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Rect f57232B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f57233C;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Paint f57234z;

    c(com.airbnb.lottie.a aVar, d dVar) {
        super(aVar, dVar);
        this.f57234z = new p186o2.a(3);
        this.f57231A = new Rect();
        this.f57232B = new Rect();
    }

    private Bitmap K() {
        return this.f57210n.t(this.f57211o.k());
    }

    @Override // p277v2.a, p238s2.f
    public <T> void d(T t10, A2.c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == j.f48785E) {
            if (cVar == null) {
                this.f57233C = null;
            } else {
                this.f57233C = new p(cVar);
            }
        }
    }

    @Override // p277v2.a, p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        Bitmap bitmapK = K();
        if (bitmapK != null) {
            rectF.set(0.0f, 0.0f, bitmapK.getWidth() * h.e(), bitmapK.getHeight() * h.e());
            this.f57209m.mapRect(rectF);
        }
    }

    @Override // p277v2.a
    public void t(Canvas canvas, Matrix matrix, int i10) {
        Bitmap bitmapK = K();
        if (bitmapK == null || bitmapK.isRecycled()) {
            return;
        }
        float fE = h.e();
        this.f57234z.setAlpha(i10);
        a<ColorFilter, ColorFilter> aVar = this.f57233C;
        if (aVar != null) {
            this.f57234z.setColorFilter(aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f57231A.set(0, 0, bitmapK.getWidth(), bitmapK.getHeight());
        this.f57232B.set(0, 0, (int) (bitmapK.getWidth() * fE), (int) (bitmapK.getHeight() * fE));
        canvas.drawBitmap(bitmapK, this.f57231A, this.f57232B, this.f57234z);
        canvas.restore();
    }
}
