package p199p2;

import A2.c;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import p212q2.a;
import p212q2.o;
import p238s2.e;
import p238s2.f;
import p251t2.l;
import p264u2.b;
import p264u2.n;
import p329z2.h;

/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements e, m, a.b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f49859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f49860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f49861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f49862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f49863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f49864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f49865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c> f49866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.a f49867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<m> f49868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private o f49869k;

    public d(com.airbnb.lottie.a aVar, p277v2.a aVar2, n nVar) {
        this(aVar, aVar2, nVar.c(), nVar.d(), f(aVar, aVar2, nVar.b()), h(nVar.b()));
    }

    private static List<c> f(com.airbnb.lottie.a aVar, p277v2.a aVar2, List<b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVarA = list.get(i10).a(aVar, aVar2);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    static l h(List<b> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVar = list.get(i10);
            if (bVar instanceof l) {
                return (l) bVar;
            }
        }
        return null;
    }

    private boolean k() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f49866h.size(); i11++) {
            if ((this.f49866h.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // q2.a.b
    public void a() {
        this.f49867i.invalidateSelf();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f49866h.size());
        arrayList.addAll(list);
        for (int size = this.f49866h.size() - 1; size >= 0; size--) {
            c cVar = this.f49866h.get(size);
            cVar.b(arrayList, this.f49866h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        if (eVar.g(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                int iE = i10 + eVar.e(getName(), i10);
                for (int i11 = 0; i11 < this.f49866h.size(); i11++) {
                    c cVar = this.f49866h.get(i11);
                    if (cVar instanceof f) {
                        ((f) cVar).c(eVar, iE, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        o oVar = this.f49869k;
        if (oVar != null) {
            oVar.c(t10, cVar);
        }
    }

    @Override // p199p2.e
    public void e(RectF rectF, Matrix matrix, boolean z10) {
        this.f49861c.set(matrix);
        o oVar = this.f49869k;
        if (oVar != null) {
            this.f49861c.preConcat(oVar.f());
        }
        this.f49863e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f49866h.size() - 1; size >= 0; size--) {
            c cVar = this.f49866h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).e(this.f49863e, this.f49861c, z10);
                rectF.union(this.f49863e);
            }
        }
    }

    @Override // p199p2.e
    public void g(Canvas canvas, Matrix matrix, int i10) {
        if (this.f49865g) {
            return;
        }
        this.f49861c.set(matrix);
        o oVar = this.f49869k;
        if (oVar != null) {
            this.f49861c.preConcat(oVar.f());
            i10 = (int) (((((this.f49869k.h() == null ? 100 : this.f49869k.h().h().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f49867i.I() && k() && i10 != 255;
        if (z10) {
            this.f49860b.set(0.0f, 0.0f, 0.0f, 0.0f);
            e(this.f49860b, this.f49861c, true);
            this.f49859a.setAlpha(i10);
            h.m(canvas, this.f49860b, this.f49859a);
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.f49866h.size() - 1; size >= 0; size--) {
            c cVar = this.f49866h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).g(canvas, this.f49861c, i10);
            }
        }
        if (z10) {
            canvas.restore();
        }
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49864f;
    }

    @Override // p199p2.m
    public Path getPath() {
        this.f49861c.reset();
        o oVar = this.f49869k;
        if (oVar != null) {
            this.f49861c.set(oVar.f());
        }
        this.f49862d.reset();
        if (this.f49865g) {
            return this.f49862d;
        }
        for (int size = this.f49866h.size() - 1; size >= 0; size--) {
            c cVar = this.f49866h.get(size);
            if (cVar instanceof m) {
                this.f49862d.addPath(((m) cVar).getPath(), this.f49861c);
            }
        }
        return this.f49862d;
    }

    List<m> i() {
        if (this.f49868j == null) {
            this.f49868j = new ArrayList();
            for (int i10 = 0; i10 < this.f49866h.size(); i10++) {
                c cVar = this.f49866h.get(i10);
                if (cVar instanceof m) {
                    this.f49868j.add((m) cVar);
                }
            }
        }
        return this.f49868j;
    }

    Matrix j() {
        o oVar = this.f49869k;
        if (oVar != null) {
            return oVar.f();
        }
        this.f49861c.reset();
        return this.f49861c;
    }

    d(com.airbnb.lottie.a aVar, p277v2.a aVar2, String str, boolean z10, List<c> list, l lVar) {
        this.f49859a = new p186o2.a();
        this.f49860b = new RectF();
        this.f49861c = new Matrix();
        this.f49862d = new Path();
        this.f49863e = new RectF();
        this.f49864f = str;
        this.f49867i = aVar;
        this.f49865g = z10;
        this.f49866h = list;
        if (lVar != null) {
            o oVarB = lVar.b();
            this.f49869k = oVarB;
            oVarB.a(aVar2);
            this.f49869k.b(this);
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
