package p277v2;

import A2.c;
import S.h;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p173n2.d;
import p173n2.j;
import p212q2.p;
import p238s2.e;

/* JADX INFO: compiled from: CompositionLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b extends p277v2.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final List<p277v2.a> f57225A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final RectF f57226B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RectF f57227C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Paint f57228D;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p212q2.a<Float, Float> f57229z;

    /* JADX INFO: compiled from: CompositionLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f57230a;

        static {
            int[] iArr = new int[d.b.values().length];
            f57230a = iArr;
            try {
                iArr[d.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57230a[d.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(com.airbnb.lottie.a aVar, d dVar, List<d> list, d dVar2) {
        int i10;
        p277v2.a aVar2;
        super(aVar, dVar);
        this.f57225A = new ArrayList();
        this.f57226B = new RectF();
        this.f57227C = new RectF();
        this.f57228D = new Paint();
        p251t2.b bVarS = dVar.s();
        if (bVarS != null) {
            p212q2.a<Float, Float> aVarA = bVarS.a();
            this.f57229z = aVarA;
            i(aVarA);
            this.f57229z.a(this);
        } else {
            this.f57229z = null;
        }
        h hVar = new h(dVar2.k().size());
        int size = list.size() - 1;
        p277v2.a aVar3 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            d dVar3 = list.get(size);
            p277v2.a aVarU = p277v2.a.u(dVar3, aVar, dVar2);
            if (aVarU != null) {
                hVar.l(aVarU.v().b(), aVarU);
                if (aVar3 != null) {
                    aVar3.E(aVarU);
                    aVar3 = null;
                } else {
                    this.f57225A.add(0, aVarU);
                    int i11 = a.f57230a[dVar3.f().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        aVar3 = aVarU;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < hVar.o(); i10++) {
            p277v2.a aVar4 = (p277v2.a) hVar.f(hVar.j(i10));
            if (aVar4 != null && (aVar2 = (p277v2.a) hVar.f(aVar4.v().h())) != null) {
                aVar4.G(aVar2);
            }
        }
    }

    @Override // p277v2.a
    protected void D(e eVar, int i10, List<e> list, e eVar2) {
        for (int i11 = 0; i11 < this.f57225A.size(); i11++) {
            this.f57225A.get(i11).c(eVar, i10, list, eVar2);
        }
    }

    @Override // p277v2.a
    public void F(boolean z10) {
        super.F(z10);
        Iterator<p277v2.a> it = this.f57225A.iterator();
        while (it.hasNext()) {
            it.next().F(z10);
        }
    }

    @Override // p277v2.a
    public void H(float f10) {
        super.H(f10);
        if (this.f57229z != null) {
            f10 = ((this.f57229z.h().floatValue() * this.f57211o.a().i()) - this.f57211o.a().p()) / (this.f57210n.p().e() + 0.01f);
        }
        if (this.f57229z == null) {
            f10 -= this.f57211o.p();
        }
        if (this.f57211o.t() != 0.0f && !"__container".equals(this.f57211o.g())) {
            f10 /= this.f57211o.t();
        }
        for (int size = this.f57225A.size() - 1; size >= 0; size--) {
            this.f57225A.get(size).H(f10);
        }
    }

    @Override // p277v2.a, p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == j.f48783C) {
            if (cVar == null) {
                p212q2.a<Float, Float> aVar = this.f57229z;
                if (aVar != null) {
                    aVar.n(null);
                    return;
                }
                return;
            }
            p pVar = new p(cVar);
            this.f57229z = pVar;
            pVar.a(this);
            i(this.f57229z);
        }
    }

    @Override // p277v2.a, p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        super.e(rectF, matrix, z10);
        for (int size = this.f57225A.size() - 1; size >= 0; size--) {
            this.f57226B.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f57225A.get(size).e(this.f57226B, this.f57209m, true);
            rectF.union(this.f57226B);
        }
    }

    @Override // p277v2.a
    void t(Canvas canvas, Matrix matrix, int i10) {
        p173n2.c.a("CompositionLayer#draw");
        this.f57227C.set(0.0f, 0.0f, this.f57211o.j(), this.f57211o.i());
        matrix.mapRect(this.f57227C);
        boolean z10 = this.f57210n.I() && this.f57225A.size() > 1 && i10 != 255;
        if (z10) {
            this.f57228D.setAlpha(i10);
            p329z2.h.m(canvas, this.f57227C, this.f57228D);
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.f57225A.size() - 1; size >= 0; size--) {
            if (!this.f57227C.isEmpty() ? canvas.clipRect(this.f57227C) : true) {
                this.f57225A.get(size).g(canvas, matrix, i10);
            }
        }
        canvas.restore();
        p173n2.c.b("CompositionLayer#draw");
    }
}
