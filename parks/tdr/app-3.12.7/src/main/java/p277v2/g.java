package p277v2;

import A2.c;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p173n2.j;
import p212q2.a;
import p212q2.p;

/* JADX INFO: compiled from: SolidLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Paint f57273A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final float[] f57274B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Path f57275C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final d f57276D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f57277E;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f57278z;

    g(com.airbnb.lottie.a aVar, d dVar) {
        super(aVar, dVar);
        this.f57278z = new RectF();
        p186o2.a aVar2 = new p186o2.a();
        this.f57273A = aVar2;
        this.f57274B = new float[8];
        this.f57275C = new Path();
        this.f57276D = dVar;
        aVar2.setAlpha(0);
        aVar2.setStyle(Paint.Style.FILL);
        aVar2.setColor(dVar.m());
    }

    @Override // p277v2.a, p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == j.f48785E) {
            if (cVar == null) {
                this.f57277E = null;
            } else {
                this.f57277E = new p(cVar);
            }
        }
    }

    @Override // p277v2.a, p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        this.f57278z.set(0.0f, 0.0f, this.f57276D.o(), this.f57276D.n());
        this.f57209m.mapRect(this.f57278z);
        rectF.set(this.f57278z);
    }

    @Override // p277v2.a
    public void t(Canvas canvas, Matrix matrix, int i10) {
        int iAlpha = Color.alpha(this.f57276D.m());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i10 / 255.0f) * (((iAlpha / 255.0f) * (this.f57218v.h() == null ? 100 : this.f57218v.h().h().intValue())) / 100.0f) * 255.0f);
        this.f57273A.setAlpha(iIntValue);
        a<ColorFilter, ColorFilter> aVar = this.f57277E;
        if (aVar != null) {
            this.f57273A.setColorFilter(aVar.h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f57274B;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f57276D.o();
            float[] fArr2 = this.f57274B;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f57276D.o();
            this.f57274B[5] = this.f57276D.n();
            float[] fArr3 = this.f57274B;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f57276D.n();
            matrix.mapPoints(this.f57274B);
            this.f57275C.reset();
            Path path = this.f57275C;
            float[] fArr4 = this.f57274B;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f57275C;
            float[] fArr5 = this.f57274B;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f57275C;
            float[] fArr6 = this.f57274B;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f57275C;
            float[] fArr7 = this.f57274B;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f57275C;
            float[] fArr8 = this.f57274B;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f57275C.close();
            canvas.drawPath(this.f57275C, this.f57273A);
        }
    }
}
