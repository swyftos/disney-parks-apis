package de;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class d implements e, m, ee.a.b, ie.f {
    private final pe.k.a a;
    private final RectF b;
    private final pe.k c;
    private final Matrix d;
    private final Path e;
    private final RectF f;
    private final String g;
    private final boolean h;
    private final List<c> i;
    private final com.airbnb.lottie.p j;
    private List<m> k;
    private ee.p l;

    public d(com.airbnb.lottie.p pVar, le.b bVar, ke.q qVar, be.j jVar) {
        this(pVar, bVar, qVar.c(), qVar.d(), f(pVar, jVar, bVar, qVar.b()), j(qVar.b()));
    }

    private static List<c> f(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar, List<ke.c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            c cVarA = list.get(i).a(pVar, jVar, bVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    static je.n j(List<ke.c> list) {
        for (int i = 0; i < list.size(); i++) {
            ke.c cVar = list.get(i);
            if (cVar instanceof je.n) {
                return (je.n) cVar;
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

    @Override // ie.f
    public void c(ie.e eVar, int i, List<ie.e> list, ie.e eVar2) {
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
                    if (cVar instanceof ie.f) {
                        ((ie.f) cVar).c(eVar, iE, list, eVar2);
                    }
                }
            }
        }
    }

    @Override // de.e
    public void d(Canvas canvas, Matrix matrix, int i, pe.b bVar) {
        if (this.h) {
            return;
        }
        this.d.set(matrix);
        ee.p pVar = this.l;
        if (pVar != null) {
            this.d.preConcat(pVar.f());
            i = (int) (((((this.l.h() == null ? 100 : this.l.h().h().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = (this.j.j0() && n() && i != 255) || (bVar != null && this.j.k0() && n());
        int i2 = z ? 255 : i;
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            e(this.b, matrix, true);
            pe.k.a aVar = this.a;
            aVar.a = i;
            if (bVar != null) {
                bVar.b(aVar);
                bVar = null;
            } else {
                aVar.d = null;
            }
            canvas = this.c.i(canvas, this.b, this.a);
        } else if (bVar != null) {
            pe.b bVar2 = new pe.b(bVar);
            bVar2.i(i2);
            bVar = bVar2;
        }
        for (int size = this.i.size() - 1; size >= 0; size--) {
            c cVar = this.i.get(size);
            if (cVar instanceof e) {
                ((e) cVar).d(canvas, this.d, i2, bVar);
            }
        }
        if (z) {
            this.c.e();
        }
    }

    @Override // de.e
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.d.set(matrix);
        ee.p pVar = this.l;
        if (pVar != null) {
            this.d.preConcat(pVar.f());
        }
        this.f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.i.size() - 1; size >= 0; size--) {
            c cVar = this.i.get(size);
            if (cVar instanceof e) {
                ((e) cVar).e(this.f, this.d, z);
                rectF.union(this.f);
            }
        }
    }

    @Override // ee.a.b
    public void g() {
        this.j.invalidateSelf();
    }

    @Override // de.c
    public String getName() {
        return this.g;
    }

    @Override // de.m
    public Path getPath() {
        this.d.reset();
        ee.p pVar = this.l;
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

    @Override // de.c
    public void h(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.i.size());
        arrayList.addAll(list);
        for (int size = this.i.size() - 1; size >= 0; size--) {
            c cVar = this.i.get(size);
            cVar.h(arrayList, this.i.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        ee.p pVar = this.l;
        if (pVar != null) {
            pVar.c(t, cVar);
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
        ee.p pVar = this.l;
        if (pVar != null) {
            return pVar.f();
        }
        this.d.reset();
        return this.d;
    }

    d(com.airbnb.lottie.p pVar, le.b bVar, String str, boolean z, List<c> list, je.n nVar) {
        this.a = new pe.k.a();
        this.b = new RectF();
        this.c = new pe.k();
        this.d = new Matrix();
        this.e = new Path();
        this.f = new RectF();
        this.g = str;
        this.j = pVar;
        this.h = z;
        this.i = list;
        if (nVar != null) {
            ee.p pVarB = nVar.b();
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
            ((j) arrayList.get(size2)).f(list.listIterator(list.size()));
        }
    }
}
