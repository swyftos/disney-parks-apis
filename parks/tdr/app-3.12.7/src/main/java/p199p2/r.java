package p199p2;

import A2.c;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import p173n2.j;
import p212q2.b;
import p264u2.p;
import p277v2.a;

/* JADX INFO: compiled from: StrokeContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class r extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final a f49966o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f49967p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f49968q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p212q2.a<Integer, Integer> f49969r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p212q2.a<ColorFilter, ColorFilter> f49970s;

    public r(com.airbnb.lottie.a aVar, a aVar2, p pVar) {
        super(aVar, aVar2, pVar.b().a(), pVar.e().a(), pVar.g(), pVar.i(), pVar.j(), pVar.f(), pVar.d());
        this.f49966o = aVar2;
        this.f49967p = pVar.h();
        this.f49968q = pVar.k();
        p212q2.a<Integer, Integer> aVarA = pVar.c().a();
        this.f49969r = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
    }

    @Override // p199p2.a, p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        super.d(t10, cVar);
        if (t10 == j.f48788b) {
            this.f49969r.n(cVar);
            return;
        }
        if (t10 == j.f48785E) {
            p212q2.a<ColorFilter, ColorFilter> aVar = this.f49970s;
            if (aVar != null) {
                this.f49966o.C(aVar);
            }
            if (cVar == null) {
                this.f49970s = null;
                return;
            }
            p212q2.p pVar = new p212q2.p(cVar);
            this.f49970s = pVar;
            pVar.a(this);
            this.f49966o.i(this.f49969r);
        }
    }

    @Override // p199p2.a, p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (this.f49968q) {
            return;
        }
        this.f49850i.setColor(((b) this.f49969r).p());
        p212q2.a<ColorFilter, ColorFilter> aVar = this.f49970s;
        if (aVar != null) {
            this.f49850i.setColorFilter(aVar.h());
        }
        super.g(canvas, matrix, i10);
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49967p;
    }
}
