package p082q2;

import A2.h;
import B2.c;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p087r2.a;
import p087r2.o;
import p097t2.e;
import p097t2.f;
import p101u2.l;
import p106v2.b;
import p106v2.n;

/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements e, m, a.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f19422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f19423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f19424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f19425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f19426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f19427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f19428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c> f19429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.a f19430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<m> f19431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private o f19432k;

    public d(com.airbnb.lottie.a aVar, p110w2.a aVar2, n nVar) {
        this(aVar, aVar2, nVar.c(), nVar.d(), f(aVar, aVar2, nVar.b()), h(nVar.b()));
    }

    private static List<c> f(com.airbnb.lottie.a aVar, p110w2.a aVar2, List<b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i5 = 0; i5 < list.size(); i5++) {
            c cVarA = list.get(i5).a(aVar, aVar2);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    static l h(List<b> list) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            b bVar = list.get(i5);
            if (bVar instanceof l) {
                return (l) bVar;
            }
        }
        return null;
    }

    private boolean k() {
        int i5 = 0;
        for (int i6 = 0; i6 < this.f19429h.size(); i6++) {
            if ((this.f19429h.get(i6) instanceof e) && (i5 = i5 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // r2.a.b
    public void a() {
        this.f19430i.invalidateSelf();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f19429h.size());
        arrayList.addAll(list);
        for (int size = this.f19429h.size() - 1; size >= 0; size--) {
            c cVar = this.f19429h.get(size);
            cVar.b(arrayList, this.f19429h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        o oVar = this.f19432k;
        if (oVar != null) {
            oVar.c(t5, cVar);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        if (eVar.g(getName(), i5) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i5)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i5)) {
                int iE = i5 + eVar.e(getName(), i5);
                for (int i6 = 0; i6 < this.f19429h.size(); i6++) {
                    c cVar = this.f19429h.get(i6);
                    if (cVar instanceof f) {
                        ((f) cVar).d(eVar, iE, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // p082q2.e
    public void e(RectF rectF, Matrix matrix, boolean z4) {
        this.f19424c.set(matrix);
        o oVar = this.f19432k;
        if (oVar != null) {
            this.f19424c.preConcat(oVar.f());
        }
        this.f19426e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f19429h.size() - 1; size >= 0; size--) {
            c cVar = this.f19429h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).e(this.f19426e, this.f19424c, z4);
                rectF.union(this.f19426e);
            }
        }
    }

    @Override // p082q2.e
    public void g(Canvas canvas, Matrix matrix, int i5) {
        if (this.f19428g) {
            return;
        }
        this.f19424c.set(matrix);
        o oVar = this.f19432k;
        if (oVar != null) {
            this.f19424c.preConcat(oVar.f());
            i5 = (int) (((((this.f19432k.h() == null ? 100 : this.f19432k.h().h().intValue()) / 100.0f) * i5) / 255.0f) * 255.0f);
        }
        boolean z4 = this.f19430i.I() && k() && i5 != 255;
        if (z4) {
            this.f19423b.set(0.0f, 0.0f, 0.0f, 0.0f);
            e(this.f19423b, this.f19424c, true);
            this.f19422a.setAlpha(i5);
            h.m(canvas, this.f19423b, this.f19422a);
        }
        if (z4) {
            i5 = 255;
        }
        for (int size = this.f19429h.size() - 1; size >= 0; size--) {
            c cVar = this.f19429h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).g(canvas, this.f19424c, i5);
            }
        }
        if (z4) {
            canvas.restore();
        }
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19427f;
    }

    @Override // p082q2.m
    public Path getPath() {
        this.f19424c.reset();
        o oVar = this.f19432k;
        if (oVar != null) {
            this.f19424c.set(oVar.f());
        }
        this.f19425d.reset();
        if (this.f19428g) {
            return this.f19425d;
        }
        for (int size = this.f19429h.size() - 1; size >= 0; size--) {
            c cVar = this.f19429h.get(size);
            if (cVar instanceof m) {
                this.f19425d.addPath(((m) cVar).getPath(), this.f19424c);
            }
        }
        return this.f19425d;
    }

    List<m> i() {
        if (this.f19431j == null) {
            this.f19431j = new ArrayList();
            for (int i5 = 0; i5 < this.f19429h.size(); i5++) {
                c cVar = this.f19429h.get(i5);
                if (cVar instanceof m) {
                    this.f19431j.add((m) cVar);
                }
            }
        }
        return this.f19431j;
    }

    Matrix j() {
        o oVar = this.f19432k;
        if (oVar != null) {
            return oVar.f();
        }
        this.f19424c.reset();
        return this.f19424c;
    }

    d(com.airbnb.lottie.a aVar, p110w2.a aVar2, String str, boolean z4, List<c> list, l lVar) {
        this.f19422a = new p077p2.a();
        this.f19423b = new RectF();
        this.f19424c = new Matrix();
        this.f19425d = new Path();
        this.f19426e = new RectF();
        this.f19427f = str;
        this.f19430i = aVar;
        this.f19428g = z4;
        this.f19429h = list;
        if (lVar != null) {
            o oVarB = lVar.b();
            this.f19432k = oVarB;
            oVarB.a(aVar2);
            this.f19432k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).f(list.listIterator(list.size()));
        }
    }
}
