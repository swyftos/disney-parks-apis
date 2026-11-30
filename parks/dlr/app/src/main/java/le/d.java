package le;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import be.a0;
import be.e0;
import com.airbnb.lottie.p;
import ee.q;
import pe.k;
import pe.l;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class d extends b {
    private final Paint E;
    private final Rect F;
    private final Rect G;
    private final RectF H;
    private final a0 I;
    private ee.a<ColorFilter, ColorFilter> J;
    private ee.a<Bitmap, Bitmap> K;
    private ee.c L;
    private k M;
    private k.a N;

    d(p pVar, e eVar) {
        super(pVar, eVar);
        this.E = new ce.a(3);
        this.F = new Rect();
        this.G = new Rect();
        this.H = new RectF();
        this.I = pVar.T(eVar.n());
        if (z() != null) {
            this.L = new ee.c(this, this, z());
        }
    }

    private Bitmap P() {
        Bitmap bitmapH;
        ee.a<Bitmap, Bitmap> aVar = this.K;
        if (aVar != null && (bitmapH = aVar.h()) != null) {
            return bitmapH;
        }
        Bitmap bitmapK = this.p.K(this.q.n());
        if (bitmapK != null) {
            return bitmapK;
        }
        a0 a0Var = this.I;
        if (a0Var != null) {
            return a0Var.b();
        }
        return null;
    }

    @Override // le.b, de.e
    public void e(RectF rectF, Matrix matrix, boolean z) {
        Bitmap bitmapP;
        super.e(rectF, matrix, z);
        if (this.I != null) {
            float fE = l.e();
            if (this.p.U() || (bitmapP = P()) == null) {
                rectF.set(0.0f, 0.0f, this.I.f() * fE, this.I.d() * fE);
            } else {
                rectF.set(0.0f, 0.0f, bitmapP.getWidth() * fE, bitmapP.getHeight() * fE);
            }
            this.o.mapRect(rectF);
        }
    }

    @Override // le.b, ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        ee.c cVar2;
        ee.c cVar3;
        ee.c cVar4;
        ee.c cVar5;
        ee.c cVar6;
        super.i(t, cVar);
        if (t == e0.K) {
            if (cVar == null) {
                this.J = null;
                return;
            } else {
                this.J = new q(cVar);
                return;
            }
        }
        if (t == e0.N) {
            if (cVar == null) {
                this.K = null;
                return;
            } else {
                this.K = new q(cVar);
                return;
            }
        }
        if (t == e0.e && (cVar6 = this.L) != null) {
            cVar6.b(cVar);
            return;
        }
        if (t == e0.G && (cVar5 = this.L) != null) {
            cVar5.e(cVar);
            return;
        }
        if (t == e0.H && (cVar4 = this.L) != null) {
            cVar4.c(cVar);
            return;
        }
        if (t == e0.I && (cVar3 = this.L) != null) {
            cVar3.d(cVar);
        } else {
            if (t != e0.J || (cVar2 = this.L) == null) {
                return;
            }
            cVar2.f(cVar);
        }
    }

    @Override // le.b
    public void u(Canvas canvas, Matrix matrix, int i, pe.b bVar) {
        Bitmap bitmapP = P();
        if (bitmapP == null || bitmapP.isRecycled() || this.I == null) {
            return;
        }
        float fE = l.e();
        this.E.setAlpha(i);
        ee.a<ColorFilter, ColorFilter> aVar = this.J;
        if (aVar != null) {
            this.E.setColorFilter(aVar.h());
        }
        ee.c cVar = this.L;
        if (cVar != null) {
            bVar = cVar.a(matrix, i);
        }
        this.F.set(0, 0, bitmapP.getWidth(), bitmapP.getHeight());
        if (this.p.U()) {
            this.G.set(0, 0, (int) (this.I.f() * fE), (int) (this.I.d() * fE));
        } else {
            this.G.set(0, 0, (int) (bitmapP.getWidth() * fE), (int) (bitmapP.getHeight() * fE));
        }
        boolean z = bVar != null;
        if (z) {
            if (this.M == null) {
                this.M = new k();
            }
            if (this.N == null) {
                this.N = new k.a();
            }
            this.N.f();
            bVar.d(i, this.N);
            RectF rectF = this.H;
            Rect rect = this.G;
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            matrix.mapRect(this.H);
            canvas = this.M.i(canvas, this.H, this.N);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapP, this.F, this.G, this.E);
        if (z) {
            this.M.e();
        }
        canvas.restore();
    }
}
