package wd;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class p implements e, m, j, xd.a.b, k {
    private final Matrix a = new Matrix();
    private final Path b = new Path();
    private final com.airbnb.lottie.p c;
    private final ee.b d;
    private final String e;
    private final boolean f;
    private final xd.a<Float, Float> g;
    private final xd.a<Float, Float> h;
    private final xd.p i;
    private d j;

    public p(com.airbnb.lottie.p pVar, ee.b bVar, de.m mVar) {
        this.c = pVar;
        this.d = bVar;
        this.e = mVar.c();
        this.f = mVar.f();
        xd.d dVarJ = mVar.b().j();
        this.g = dVarJ;
        bVar.j(dVarJ);
        dVarJ.a(this);
        xd.d dVarJ2 = mVar.d().j();
        this.h = dVarJ2;
        bVar.j(dVarJ2);
        dVarJ2.a(this);
        xd.p pVarB = mVar.e().b();
        this.i = pVarB;
        pVarB.a(bVar);
        pVarB.b(this);
    }

    @Override // wd.e
    public void b(RectF rectF, Matrix matrix, boolean z) {
        this.j.b(rectF, matrix, z);
    }

    @Override // wd.j
    public void c(ListIterator<c> listIterator) {
        if (this.j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.j = new d(this.c, this.d, "Repeater", this.f, arrayList, null);
    }

    @Override // xd.a.b
    public void d() {
        this.c.invalidateSelf();
    }

    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        this.j.e(list, list2);
    }

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        ie.j.k(eVar, i, list, eVar2, this);
        for (int i2 = 0; i2 < this.j.k().size(); i2++) {
            c cVar = this.j.k().get(i2);
            if (cVar instanceof k) {
                ie.j.k(eVar, i, list, eVar2, (k) cVar);
            }
        }
    }

    @Override // wd.c
    public String getName() {
        return this.e;
    }

    @Override // wd.m
    public Path getPath() {
        Path path = this.j.getPath();
        this.b.reset();
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.a.set(this.i.g(i + fFloatValue2));
            this.b.addPath(path, this.a);
        }
        return this.b;
    }

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        if (this.i.c(t, cVar)) {
            return;
        }
        if (t == e0.u) {
            this.g.o(cVar);
        } else if (t == e0.v) {
            this.h.o(cVar);
        }
    }

    @Override // wd.e
    public void i(Canvas canvas, Matrix matrix, int i, ie.b bVar) {
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        float fFloatValue3 = this.i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.i.e().h().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.g(f + fFloatValue2));
            this.j.i(canvas, this.a, (int) (i * ie.j.i(fFloatValue3, fFloatValue4, f / fFloatValue)), bVar);
        }
    }
}
