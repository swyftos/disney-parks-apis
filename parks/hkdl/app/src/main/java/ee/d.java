package ee;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.p;
import ie.k;
import ie.l;
import ud.a0;
import ud.e0;
import xd.q;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class d extends b {
    private final Paint E;
    private final Rect F;
    private final Rect G;
    private final RectF H;
    private final a0 I;
    private xd.a<ColorFilter, ColorFilter> J;
    private xd.a<Bitmap, Bitmap> K;
    private xd.c L;
    private k M;
    private k.a N;

    d(p pVar, e eVar) {
        super(pVar, eVar);
        this.E = new vd.a(3);
        this.F = new Rect();
        this.G = new Rect();
        this.H = new RectF();
        this.I = pVar.S(eVar.n());
        if (z() != null) {
            this.L = new xd.c(this, this, z());
        }
    }

    private Bitmap P() {
        Bitmap bitmapH;
        xd.a<Bitmap, Bitmap> aVar = this.K;
        if (aVar != null && (bitmapH = aVar.h()) != null) {
            return bitmapH;
        }
        Bitmap bitmapJ = this.p.J(this.q.n());
        if (bitmapJ != null) {
            return bitmapJ;
        }
        a0 a0Var = this.I;
        if (a0Var != null) {
            return a0Var.b();
        }
        return null;
    }

    @Override // ee.b, wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        Bitmap bitmapP;
        super.b(rectF, matrix, z);
        if (this.I != null) {
            float fE = l.e();
            if (this.p.T() || (bitmapP = P()) == null) {
                rectF.set(0.0f, 0.0f, this.I.f() * fE, this.I.d() * fE);
            } else {
                rectF.set(0.0f, 0.0f, bitmapP.getWidth() * fE, bitmapP.getHeight() * fE);
            }
            this.o.mapRect(rectF);
        }
    }

    @Override // ee.b, be.f
    public <T> void h(T t, je.c<T> cVar) {
        xd.c cVar2;
        xd.c cVar3;
        xd.c cVar4;
        xd.c cVar5;
        xd.c cVar6;
        super.h(t, cVar);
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
            cVar5.f(cVar);
            return;
        }
        if (t == e0.H && (cVar4 = this.L) != null) {
            cVar4.c(cVar);
            return;
        }
        if (t == e0.I && (cVar3 = this.L) != null) {
            cVar3.e(cVar);
        } else {
            if (t != e0.J || (cVar2 = this.L) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // ee.b
    public void u(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        Bitmap bitmapP = P();
        if (bitmapP == null || bitmapP.isRecycled() || this.I == null) {
            return;
        }
        float fE = l.e();
        this.E.setAlpha(i);
        xd.a<ColorFilter, ColorFilter> aVar = this.J;
        if (aVar != null) {
            this.E.setColorFilter(aVar.h());
        }
        xd.c cVar = this.L;
        if (cVar != null) {
            bVar = cVar.a(matrix, i);
        }
        this.F.set(0, 0, bitmapP.getWidth(), bitmapP.getHeight());
        if (this.p.T()) {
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
