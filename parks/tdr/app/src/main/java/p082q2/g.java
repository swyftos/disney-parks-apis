package p082q2;

import B2.c;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p072o2.j;
import p087r2.a;
import p087r2.b;
import p087r2.p;
import p097t2.e;
import p106v2.m;

/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f19441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f19442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p110w2.a f19443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f19445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<m> f19446f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a<Integer, Integer> f19447g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a<Integer, Integer> f19448h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a<ColorFilter, ColorFilter> f19449i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.airbnb.lottie.a f19450j;

    public g(com.airbnb.lottie.a aVar, p110w2.a aVar2, m mVar) {
        Path path = new Path();
        this.f19441a = path;
        this.f19442b = new p077p2.a(1);
        this.f19446f = new ArrayList();
        this.f19443c = aVar2;
        this.f19444d = mVar.d();
        this.f19445e = mVar.f();
        this.f19450j = aVar;
        if (mVar.b() == null || mVar.e() == null) {
            this.f19447g = null;
            this.f19448h = null;
            return;
        }
        path.setFillType(mVar.c());
        a<Integer, Integer> aVarA = mVar.b().a();
        this.f19447g = aVarA;
        aVarA.a(this);
        aVar2.i(aVarA);
        a<Integer, Integer> aVarA2 = mVar.e().a();
        this.f19448h = aVarA2;
        aVarA2.a(this);
        aVar2.i(aVarA2);
    }

    @Override // r2.a.b
    public void a() {
        this.f19450j.invalidateSelf();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        for (int i5 = 0; i5 < list2.size(); i5++) {
            c cVar = list2.get(i5);
            if (cVar instanceof m) {
                this.f19446f.add((m) cVar);
            }
        }
    }

    @Override // p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        if (t5 == j.f19193a) {
            this.f19447g.n(cVar);
            return;
        }
        if (t5 == j.f19196d) {
            this.f19448h.n(cVar);
            return;
        }
        if (t5 == j.f19191E) {
            a<ColorFilter, ColorFilter> aVar = this.f19449i;
            if (aVar != null) {
                this.f19443c.C(aVar);
            }
            if (cVar == null) {
                this.f19449i = null;
                return;
            }
            p pVar = new p(cVar);
            this.f19449i = pVar;
            pVar.a(this);
            this.f19443c.i(this.f19449i);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        A2.g.m(eVar, i5, list, eVar2, this);
    }

    @Override // p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        this.f19441a.reset();
        for (int i5 = 0; i5 < this.f19446f.size(); i5++) {
            this.f19441a.addPath(this.f19446f.get(i5).getPath(), matrix);
        }
        this.f19441a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        if (this.f19445e) {
            return;
        }
        p072o2.c.a("FillContent#draw");
        this.f19442b.setColor(((b) this.f19447g).p());
        this.f19442b.setAlpha(A2.g.d((int) ((((i5 / 255.0f) * this.f19448h.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        a<ColorFilter, ColorFilter> aVar = this.f19449i;
        if (aVar != null) {
            this.f19442b.setColorFilter(aVar.h());
        }
        this.f19441a.reset();
        for (int i6 = 0; i6 < this.f19446f.size(); i6++) {
            this.f19441a.addPath(this.f19446f.get(i6).getPath(), matrix);
        }
        canvas.drawPath(this.f19441a, this.f19442b);
        p072o2.c.b("FillContent#draw");
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19444d;
    }
}
