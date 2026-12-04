package p110w2;

import B2.c;
import S.h;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p072o2.d;
import p072o2.j;
import p087r2.p;
import p097t2.e;

/* JADX INFO: compiled from: CompositionLayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b extends p110w2.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final List<p110w2.a> f20995A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final RectF f20996B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final RectF f20997C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Paint f20998D;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p087r2.a<Float, Float> f20999z;

    /* JADX INFO: compiled from: CompositionLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21000a;

        static {
            int[] iArr = new int[d.b.values().length];
            f21000a = iArr;
            try {
                iArr[d.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21000a[d.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(com.airbnb.lottie.a aVar, d dVar, List<d> list, d dVar2) {
        int i5;
        p110w2.a aVar2;
        super(aVar, dVar);
        this.f20995A = new ArrayList();
        this.f20996B = new RectF();
        this.f20997C = new RectF();
        this.f20998D = new Paint();
        p101u2.b bVarS = dVar.s();
        if (bVarS != null) {
            p087r2.a<Float, Float> aVarA = bVarS.a();
            this.f20999z = aVarA;
            i(aVarA);
            this.f20999z.a(this);
        } else {
            this.f20999z = null;
        }
        h hVar = new h(dVar2.k().size());
        int size = list.size() - 1;
        p110w2.a aVar3 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            d dVar3 = list.get(size);
            p110w2.a aVarU = p110w2.a.u(dVar3, aVar, dVar2);
            if (aVarU != null) {
                hVar.l(aVarU.v().b(), aVarU);
                if (aVar3 != null) {
                    aVar3.E(aVarU);
                    aVar3 = null;
                } else {
                    this.f20995A.add(0, aVarU);
                    int i6 = a.f21000a[dVar3.f().ordinal()];
                    if (i6 == 1 || i6 == 2) {
                        aVar3 = aVarU;
                    }
                }
            }
            size--;
        }
        for (i5 = 0; i5 < hVar.o(); i5++) {
            p110w2.a aVar4 = (p110w2.a) hVar.f(hVar.j(i5));
            if (aVar4 != null && (aVar2 = (p110w2.a) hVar.f(aVar4.v().h())) != null) {
                aVar4.G(aVar2);
            }
        }
    }

    @Override // p110w2.a
    protected void D(e eVar, int i5, List<e> list, e eVar2) {
        for (int i6 = 0; i6 < this.f20995A.size(); i6++) {
            this.f20995A.get(i6).d(eVar, i5, list, eVar2);
        }
    }

    @Override // p110w2.a
    public void F(boolean z4) {
        super.F(z4);
        Iterator<p110w2.a> it = this.f20995A.iterator();
        while (it.hasNext()) {
            it.next().F(z4);
        }
    }

    @Override // p110w2.a
    public void H(float f5) {
        super.H(f5);
        if (this.f20999z != null) {
            f5 = ((this.f20999z.h().floatValue() * this.f20981o.a().i()) - this.f20981o.a().p()) / (this.f20980n.p().e() + 0.01f);
        }
        if (this.f20999z == null) {
            f5 -= this.f20981o.p();
        }
        if (this.f20981o.t() != 0.0f && !"__container".equals(this.f20981o.g())) {
            f5 /= this.f20981o.t();
        }
        for (int size = this.f20995A.size() - 1; size >= 0; size--) {
            this.f20995A.get(size).H(f5);
        }
    }

    @Override // p110w2.a, p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        super.c(t5, cVar);
        if (t5 == j.f19189C) {
            if (cVar == null) {
                p087r2.a<Float, Float> aVar = this.f20999z;
                if (aVar != null) {
                    aVar.n(null);
                    return;
                }
                return;
            }
            p pVar = new p(cVar);
            this.f20999z = pVar;
            pVar.a(this);
            i(this.f20999z);
        }
    }

    @Override // p110w2.a, p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        super.e(rectF, matrix, z4);
        for (int size = this.f20995A.size() - 1; size >= 0; size--) {
            this.f20996B.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f20995A.get(size).e(this.f20996B, this.f20979m, true);
            rectF.union(this.f20996B);
        }
    }

    @Override // p110w2.a
    void t(Canvas canvas, Matrix matrix, int i5) {
        p072o2.c.a("CompositionLayer#draw");
        this.f20997C.set(0.0f, 0.0f, this.f20981o.j(), this.f20981o.i());
        matrix.mapRect(this.f20997C);
        boolean z4 = this.f20980n.I() && this.f20995A.size() > 1 && i5 != 255;
        if (z4) {
            this.f20998D.setAlpha(i5);
            A2.h.m(canvas, this.f20997C, this.f20998D);
        } else {
            canvas.save();
        }
        if (z4) {
            i5 = 255;
        }
        for (int size = this.f20995A.size() - 1; size >= 0; size--) {
            if (!this.f20997C.isEmpty() ? canvas.clipRect(this.f20997C) : true) {
                this.f20995A.get(size).g(canvas, matrix, i5);
            }
        }
        canvas.restore();
        p072o2.c.b("CompositionLayer#draw");
    }
}
