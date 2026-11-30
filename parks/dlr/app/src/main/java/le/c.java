package le;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.collection.b0;
import be.e0;
import be.j;
import com.airbnb.lottie.p;
import ee.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pe.k;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class c extends b {
    private ee.a<Float, Float> E;
    private final List<b> F;
    private final RectF G;
    private final RectF H;
    private final RectF I;
    private final k J;
    private final k.a K;
    private float L;
    private boolean M;
    private ee.c N;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.b.values().length];
            a = iArr;
            try {
                iArr[e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(p pVar, e eVar, List<e> list, j jVar) {
        int i;
        b bVar;
        super(pVar, eVar);
        this.F = new ArrayList();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new k();
        this.K = new k.a();
        this.M = true;
        je.b bVarV = eVar.v();
        if (bVarV != null) {
            ee.d dVarA = bVarV.a();
            this.E = dVarA;
            j(dVarA);
            this.E.a(this);
        } else {
            this.E = null;
        }
        b0 b0Var = new b0(jVar.k().size());
        int size = list.size() - 1;
        b bVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar2 = list.get(size);
            b bVarV2 = b.v(this, eVar2, pVar, jVar);
            if (bVarV2 != null) {
                b0Var.h(bVarV2.A().e(), bVarV2);
                if (bVar2 != null) {
                    bVar2.J(bVarV2);
                    bVar2 = null;
                } else {
                    this.F.add(0, bVarV2);
                    int i2 = a.a[eVar2.i().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        bVar2 = bVarV2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < b0Var.l(); i++) {
            b bVar3 = (b) b0Var.d(b0Var.g(i));
            if (bVar3 != null && (bVar = (b) b0Var.d(bVar3.A().k())) != null) {
                bVar3.L(bVar);
            }
        }
        if (z() != null) {
            this.N = new ee.c(this, this, z());
        }
    }

    @Override // le.b
    protected void I(ie.e eVar, int i, List<ie.e> list, ie.e eVar2) {
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            this.F.get(i2).c(eVar, i, list, eVar2);
        }
    }

    @Override // le.b
    public void K(boolean z) {
        super.K(z);
        Iterator<b> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().K(z);
        }
    }

    @Override // le.b
    public void M(float f) {
        if (be.f.h()) {
            be.f.b("CompositionLayer#setProgress");
        }
        this.L = f;
        super.M(f);
        if (this.E != null) {
            f = ((this.E.h().floatValue() * this.q.c().i()) - this.q.c().p()) / (this.p.N().e() + 0.01f);
        }
        if (this.E == null) {
            f -= this.q.s();
        }
        if (this.q.w() != 0.0f && !"__container".equals(this.q.j())) {
            f /= this.q.w();
        }
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.F.get(size).M(f);
        }
        if (be.f.h()) {
            be.f.c("CompositionLayer#setProgress");
        }
    }

    public float P() {
        return this.L;
    }

    public void Q(boolean z) {
        this.M = z;
    }

    @Override // le.b, de.e
    public void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.G.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.F.get(size).e(this.G, this.o, true);
            rectF.union(this.G);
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
        if (t == e0.E) {
            if (cVar == null) {
                ee.a<Float, Float> aVar = this.E;
                if (aVar != null) {
                    aVar.o(null);
                    return;
                }
                return;
            }
            q qVar = new q(cVar);
            this.E = qVar;
            qVar.a(this);
            j(this.E);
            return;
        }
        if (t == e0.e && (cVar6 = this.N) != null) {
            cVar6.b(cVar);
            return;
        }
        if (t == e0.G && (cVar5 = this.N) != null) {
            cVar5.e(cVar);
            return;
        }
        if (t == e0.H && (cVar4 = this.N) != null) {
            cVar4.c(cVar);
            return;
        }
        if (t == e0.I && (cVar3 = this.N) != null) {
            cVar3.d(cVar);
        } else {
            if (t != e0.J || (cVar2 = this.N) == null) {
                return;
            }
            cVar2.f(cVar);
        }
    }

    @Override // le.b
    void u(Canvas canvas, Matrix matrix, int i, pe.b bVar) {
        Canvas canvasI;
        if (be.f.h()) {
            be.f.b("CompositionLayer#draw");
        }
        boolean z = false;
        boolean z2 = (bVar == null && this.N == null) ? false : true;
        if ((this.p.j0() && this.F.size() > 1 && i != 255) || (z2 && this.p.k0())) {
            z = true;
        }
        int i2 = z ? 255 : i;
        ee.c cVar = this.N;
        if (cVar != null) {
            bVar = cVar.a(matrix, i2);
        }
        if (this.M || !"__container".equals(this.q.j())) {
            this.H.set(0.0f, 0.0f, this.q.m(), this.q.l());
            matrix.mapRect(this.H);
        } else {
            this.H.setEmpty();
            Iterator<b> it = this.F.iterator();
            while (it.hasNext()) {
                it.next().e(this.I, matrix, true);
                this.H.union(this.I);
            }
        }
        if (z) {
            this.K.f();
            k.a aVar = this.K;
            aVar.a = i;
            if (bVar != null) {
                bVar.b(aVar);
                bVar = null;
            }
            canvasI = this.J.i(canvas, this.H, this.K);
        } else {
            canvasI = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.H)) {
            for (int size = this.F.size() - 1; size >= 0; size--) {
                this.F.get(size).d(canvasI, matrix, i2, bVar);
            }
        }
        if (z) {
            this.J.e();
        }
        canvas.restore();
        if (be.f.h()) {
            be.f.c("CompositionLayer#draw");
        }
    }
}
