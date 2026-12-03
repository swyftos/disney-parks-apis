package p110w2;

import B2.c;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p072o2.j;
import p087r2.a;
import p087r2.p;

/* JADX INFO: compiled from: SolidLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Paint f21043A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float[] f21044B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Path f21045C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final d f21046D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f21047E;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f21048z;

    g(com.airbnb.lottie.a aVar, d dVar) {
        super(aVar, dVar);
        this.f21048z = new RectF();
        p077p2.a aVar2 = new p077p2.a();
        this.f21043A = aVar2;
        this.f21044B = new float[8];
        this.f21045C = new Path();
        this.f21046D = dVar;
        aVar2.setAlpha(0);
        aVar2.setStyle(Paint.Style.FILL);
        aVar2.setColor(dVar.m());
    }

    @Override // p110w2.a, p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        super.c(t5, cVar);
        if (t5 == j.f19191E) {
            if (cVar == null) {
                this.f21047E = null;
            } else {
                this.f21047E = new p(cVar);
            }
        }
    }

    @Override // p110w2.a, p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        super.e(rectF, matrix, z4);
        this.f21048z.set(0.0f, 0.0f, this.f21046D.o(), this.f21046D.n());
        this.f20979m.mapRect(this.f21048z);
        rectF.set(this.f21048z);
    }

    @Override // p110w2.a
    public void t(Canvas canvas, Matrix matrix, int i5) {
        int iAlpha = Color.alpha(this.f21046D.m());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i5 / 255.0f) * (((iAlpha / 255.0f) * (this.f20988v.h() == null ? 100 : this.f20988v.h().h().intValue())) / 100.0f) * 255.0f);
        this.f21043A.setAlpha(iIntValue);
        a<ColorFilter, ColorFilter> aVar = this.f21047E;
        if (aVar != null) {
            this.f21043A.setColorFilter(aVar.h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f21044B;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f21046D.o();
            float[] fArr2 = this.f21044B;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f21046D.o();
            this.f21044B[5] = this.f21046D.n();
            float[] fArr3 = this.f21044B;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f21046D.n();
            matrix.mapPoints(this.f21044B);
            this.f21045C.reset();
            Path path = this.f21045C;
            float[] fArr4 = this.f21044B;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f21045C;
            float[] fArr5 = this.f21044B;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f21045C;
            float[] fArr6 = this.f21044B;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f21045C;
            float[] fArr7 = this.f21044B;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f21045C;
            float[] fArr8 = this.f21044B;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f21045C.close();
            canvas.drawPath(this.f21045C, this.f21043A);
        }
    }
}
