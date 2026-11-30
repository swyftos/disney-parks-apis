package wd;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class d implements e, m, xd.a.b, be.f {
    private final ie.k.a a;
    private final RectF b;
    private final ie.k c;
    private final Matrix d;
    private final Path e;
    private final RectF f;
    private final String g;
    private final boolean h;
    private final List<c> i;
    private final com.airbnb.lottie.p j;
    private List<m> k;
    private xd.p l;

    public d(com.airbnb.lottie.p pVar, ee.b bVar, de.q qVar, ud.j jVar) {
        this(pVar, bVar, qVar.c(), qVar.d(), c(pVar, jVar, bVar, qVar.b()), j(qVar.b()));
    }

    private static List<c> c(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar, List<de.c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            c cVarA = list.get(i).a(pVar, jVar, bVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    static ce.n j(List<de.c> list) {
        for (int i = 0; i < list.size(); i++) {
            de.c cVar = list.get(i);
            if (cVar instanceof ce.n) {
                return (ce.n) cVar;
            }
        }
        return null;
    }

    private boolean n() {
        int i = 0;
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            if ((this.i.get(i2) instanceof e) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        this.d.set(matrix);
        xd.p pVar = this.l;
        if (pVar != null) {
            this.d.preConcat(pVar.f());
        }
        this.f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.i.size() - 1; size >= 0; size--) {
            c cVar = this.i.get(size);
            if (cVar instanceof e) {
                ((e) cVar).b(this.f, this.d, z);
                rectF.union(this.f);
            }
        }
    }

    @Override // xd.a.b
    public void d() {
        this.j.invalidateSelf();
    }

    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.i.size());
        arrayList.addAll(list);
        for (int size = this.i.size() - 1; size >= 0; size--) {
            c cVar = this.i.get(size);
            cVar.e(arrayList, this.i.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        if (eVar.g(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i)) {
                int iE = i + eVar.e(getName(), i);
                for (int i2 = 0; i2 < this.i.size(); i2++) {
                    c cVar = this.i.get(i2);
                    if (cVar instanceof be.f) {
                        ((be.f) cVar).f(eVar, iE, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // wd.c
    public String getName() {
        return this.g;
    }

    @Override // wd.m
    public Path getPath() {
        this.d.reset();
        xd.p pVar = this.l;
        if (pVar != null) {
            this.d.set(pVar.f());
        }
        this.e.reset();
        if (this.h) {
            return this.e;
        }
        for (int size = this.i.size() - 1; size >= 0; size--) {
            c cVar = this.i.get(size);
            if (cVar instanceof m) {
                this.e.addPath(((m) cVar).getPath(), this.d);
            }
        }
        return this.e;
    }

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        xd.p pVar = this.l;
        if (pVar != null) {
            pVar.c(t, cVar);
        }
    }

    @Override // wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        if (this.h) {
            return;
        }
        this.d.set(matrix);
        xd.p pVar = this.l;
        if (pVar != null) {
            this.d.preConcat(pVar.f());
            i = (int) (((((this.l.h() == null ? 100 : this.l.h().h().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = (this.j.i0() && n() && i != 255) || (bVar != null && this.j.j0() && n());
        int i2 = z ? 255 : i;
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            b(this.b, matrix, true);
            ie.k.a aVar = this.a;
            aVar.a = i;
            if (bVar != null) {
                bVar.b(aVar);
                bVar = null;
            } else {
                aVar.d = null;
            }
            canvas = this.c.i(canvas, this.b, this.a);
        } else if (bVar != null) {
            ie.b bVar2 = new ie.b(bVar);
            bVar2.i(i2);
            bVar = bVar2;
        }
        for (int size = this.i.size() - 1; size >= 0; size--) {
            c cVar = this.i.get(size);
            if (cVar instanceof e) {
                ((e) cVar).i(canvas, this.d, i2, bVar);
            }
        }
        if (z) {
            this.c.e();
        }
    }

    public List<c> k() {
        return this.i;
    }

    List<m> l() {
        if (this.k == null) {
            this.k = new ArrayList();
            for (int i = 0; i < this.i.size(); i++) {
                c cVar = this.i.get(i);
                if (cVar instanceof m) {
                    this.k.add((m) cVar);
                }
            }
        }
        return this.k;
    }

    Matrix m() {
        xd.p pVar = this.l;
        if (pVar != null) {
            return pVar.f();
        }
        this.d.reset();
        return this.d;
    }

    d(com.airbnb.lottie.p pVar, ee.b bVar, String str, boolean z, List<c> list, ce.n nVar) {
        this.a = new ie.k.a();
        this.b = new RectF();
        this.c = new ie.k();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.j = pVar;
        this.h = z;
        this.i = list;
        if (nVar != null) {
            xd.p pVarB = nVar.b();
            this.l = pVarB;
            pVarB.a(bVar);
            this.l.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).c(list.listIterator(list.size()));
        }
    }
}
