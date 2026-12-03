package p110w2;

import A2.h;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p072o2.j;
import p087r2.a;
import p087r2.p;

/* JADX INFO: compiled from: ImageLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Rect f21001A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Rect f21002B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f21003C;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Paint f21004z;

    c(com.airbnb.lottie.a aVar, d dVar) {
        super(aVar, dVar);
        this.f21004z = new p077p2.a(3);
        this.f21001A = new Rect();
        this.f21002B = new Rect();
    }

    private Bitmap K() {
        return this.f20980n.t(this.f20981o.k());
    }

    @Override // p110w2.a, p097t2.f
    public <T> void c(T t5, B2.c<T> cVar) {
        super.c(t5, cVar);
        if (t5 == j.f19191E) {
            if (cVar == null) {
                this.f21003C = null;
            } else {
                this.f21003C = new p(cVar);
            }
        }
    }

    @Override // p110w2.a, p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        super.e(rectF, matrix, z4);
        Bitmap bitmapK = K();
        if (bitmapK != null) {
            rectF.set(0.0f, 0.0f, bitmapK.getWidth() * h.e(), bitmapK.getHeight() * h.e());
            this.f20979m.mapRect(rectF);
        }
    }

    @Override // p110w2.a
    public void t(Canvas canvas, Matrix matrix, int i5) {
        Bitmap bitmapK = K();
        if (bitmapK == null || bitmapK.isRecycled()) {
            return;
        }
        float fE = h.e();
        this.f21004z.setAlpha(i5);
        a<ColorFilter, ColorFilter> aVar = this.f21003C;
        if (aVar != null) {
            this.f21004z.setColorFilter(aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f21001A.set(0, 0, bitmapK.getWidth(), bitmapK.getHeight());
        this.f21002B.set(0, 0, (int) (bitmapK.getWidth() * fE), (int) (bitmapK.getHeight() * fE));
        canvas.drawBitmap(bitmapK, this.f21001A, this.f21002B, this.f21004z);
        canvas.restore();
    }
}
