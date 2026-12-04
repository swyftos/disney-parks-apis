package p082q2;

import B2.c;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import p072o2.j;
import p087r2.b;
import p106v2.p;
import p110w2.a;

/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class r extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final a f19529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f19530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f19531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p087r2.a<Integer, Integer> f19532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p087r2.a<ColorFilter, ColorFilter> f19533s;

    public r(com.airbnb.lottie.a aVar, a aVar2, p pVar) {
        super(aVar, aVar2, pVar.b().a(), pVar.e().a(), pVar.g(), pVar.i(), pVar.j(), pVar.f(), pVar.d());
        this.f19529o = aVar2;
        this.f19530p = pVar.h();
        this.f19531q = pVar.k();
        p087r2.a<Integer, Integer> aVarA = pVar.c().a();
        this.f19532r = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
    }

    @Override // p082q2.a, p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        super.c(t5, cVar);
        if (t5 == j.f19194b) {
            this.f19532r.n(cVar);
            return;
        }
        if (t5 == j.f19191E) {
            p087r2.a<ColorFilter, ColorFilter> aVar = this.f19533s;
            if (aVar != null) {
                this.f19529o.C(aVar);
            }
            if (cVar == null) {
                this.f19533s = null;
                return;
            }
            p087r2.p pVar = new p087r2.p(cVar);
            this.f19533s = pVar;
            pVar.a(this);
            this.f19529o.i(this.f19532r);
        }
    }

    @Override // p082q2.a, p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        if (this.f19531q) {
            return;
        }
        this.f19413i.setColor(((b) this.f19532r).p());
        p087r2.a<ColorFilter, ColorFilter> aVar = this.f19533s;
        if (aVar != null) {
            this.f19413i.setColorFilter(aVar.h());
        }
        super.g(canvas, matrix, i5);
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19530p;
    }
}
