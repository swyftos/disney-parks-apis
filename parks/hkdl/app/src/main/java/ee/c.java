package ee;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.collection.b0;
import com.airbnb.lottie.p;
import ie.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ud.e0;
import ud.j;
import xd.q;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class c extends b {
    private xd.a<Float, Float> E;
    private final List<b> F;
    private final RectF G;
    private final RectF H;
    private final RectF I;
    private final k J;
    private final k.a K;
    private float L;
    private boolean M;
    private xd.c N;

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
        ce.b bVarV = eVar.v();
        if (bVarV != null) {
            xd.d dVarJ = bVarV.j();
            this.E = dVarJ;
            j(dVarJ);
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
                b0Var.j(bVarV2.A().e(), bVarV2);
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
        for (i = 0; i < b0Var.n(); i++) {
            b bVar3 = (b) b0Var.d(b0Var.h(i));
            if (bVar3 != null && (bVar = (b) b0Var.d(bVar3.A().k())) != null) {
                bVar3.L(bVar);
            }
        }
        if (z() != null) {
            this.N = new xd.c(this, this, z());
        }
    }

    @Override // ee.b
    protected void I(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        for (int i2 = 0; i2 < this.F.size(); i2++) {
            this.F.get(i2).f(eVar, i, list, eVar2);
        }
    }

    @Override // ee.b
    public void K(boolean z) {
        super.K(z);
        Iterator<b> it = this.F.iterator();
        while (it.hasNext()) {
            it.next().K(z);
        }
    }

    @Override // ee.b
    public void M(float f) {
        if (ud.f.h()) {
            ud.f.b("CompositionLayer#setProgress");
        }
        this.L = f;
        super.M(f);
        if (this.E != null) {
            f = ((this.E.h().floatValue() * this.q.c().i()) - this.q.c().p()) / (this.p.M().e() + 0.01f);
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
        if (ud.f.h()) {
            ud.f.c("CompositionLayer#setProgress");
        }
    }

    public float P() {
        return this.L;
    }

    public void Q(boolean z) {
        this.M = z;
    }

    @Override // ee.b, wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.G.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.F.get(size).b(this.G, this.o, true);
            rectF.union(this.G);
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
        if (t == e0.E) {
            if (cVar == null) {
                xd.a<Float, Float> aVar = this.E;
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
            cVar5.f(cVar);
            return;
        }
        if (t == e0.H && (cVar4 = this.N) != null) {
            cVar4.c(cVar);
            return;
        }
        if (t == e0.I && (cVar3 = this.N) != null) {
            cVar3.e(cVar);
        } else {
            if (t != e0.J || (cVar2 = this.N) == null) {
                return;
            }
            cVar2.g(cVar);
        }
    }

    @Override // ee.b
    void u(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        Canvas canvasI;
        if (ud.f.h()) {
            ud.f.b("CompositionLayer#draw");
        }
        boolean z = false;
        boolean z2 = (bVar == null && this.N == null) ? false : true;
        if ((this.p.i0() && this.F.size() > 1 && i != 255) || (z2 && this.p.j0())) {
            z = true;
        }
        int i2 = z ? 255 : i;
        xd.c cVar = this.N;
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
                it.next().b(this.I, matrix, true);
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
                this.F.get(size).i(canvasI, matrix, i2, bVar);
            }
        }
        if (z) {
            this.J.e();
        }
        canvas.restore();
        if (ud.f.h()) {
            ud.f.c("CompositionLayer#draw");
        }
    }
}
