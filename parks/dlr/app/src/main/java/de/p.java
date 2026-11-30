package de;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import be.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes24.dex */
public class p implements e, m, j, ee.a.b, k {
    private final Matrix a = new Matrix();
    private final Path b = new Path();
    private final com.airbnb.lottie.p c;
    private final le.b d;
    private final String e;
    private final boolean f;
    private final ee.a<Float, Float> g;
    private final ee.a<Float, Float> h;
    private final ee.p i;
    private d j;

    public p(com.airbnb.lottie.p pVar, le.b bVar, ke.m mVar) {
        this.c = pVar;
        this.d = bVar;
        this.e = mVar.c();
        this.f = mVar.f();
        ee.d dVarA = mVar.b().a();
        this.g = dVarA;
        bVar.j(dVarA);
        dVarA.a(this);
        ee.d dVarA2 = mVar.d().a();
        this.h = dVarA2;
        bVar.j(dVarA2);
        dVarA2.a(this);
        ee.p pVarB = mVar.e().b();
        this.i = pVarB;
        pVarB.a(bVar);
        pVarB.b(this);
    }

    @Override // ie.f
    public void c(ie.e eVar, int i, List<ie.e> list, ie.e eVar2) {
        pe.j.k(eVar, i, list, eVar2, this);
        for (int i2 = 0; i2 < this.j.k().size(); i2++) {
            c cVar = this.j.k().get(i2);
            if (cVar instanceof k) {
                pe.j.k(eVar, i, list, eVar2, (k) cVar);
            }
        }
    }

    @Override // de.e
    public void d(Canvas canvas, Matrix matrix, int i, pe.b bVar) {
        float fFloatValue = this.g.h().floatValue();
        float fFloatValue2 = this.h.h().floatValue();
        float fFloatValue3 = this.i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.i.e().h().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.a.set(matrix);
            float f = i2;
            this.a.preConcat(this.i.g(f + fFloatValue2));
            this.j.d(canvas, this.a, (int) (i * pe.j.i(fFloatValue3, fFloatValue4, f / fFloatValue)), bVar);
        }
    }

    @Override // de.e
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.j.e(rectF, matrix, z);
    }

    @Override // de.j
    public void f(ListIterator<c> listIterator) {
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

    @Override // ee.a.b
    public void g() {
        this.c.invalidateSelf();
    }

    @Override // de.c
    public String getName() {
        return this.e;
    }

    @Override // de.m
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

    @Override // de.c
    public void h(List<c> list, List<c> list2) {
        this.j.h(list, list2);
    }

    @Override // ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        if (this.i.c(t, cVar)) {
            return;
        }
        if (t == e0.u) {
            this.g.o(cVar);
        } else if (t == e0.v) {
            this.h.o(cVar);
        }
    }
}
