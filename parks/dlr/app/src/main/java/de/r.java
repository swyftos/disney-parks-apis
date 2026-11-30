package de;

import android.graphics.Path;
import be.e0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public class r implements m, ee.a.b, k {
    private final String b;
    private final boolean c;
    private final com.airbnb.lottie.p d;
    private final ee.m e;
    private boolean f;
    private final Path a = new Path();
    private final b g = new b();

    public r(com.airbnb.lottie.p pVar, le.b bVar, ke.r rVar) {
        this.b = rVar.b();
        this.c = rVar.d();
        this.d = pVar;
        ee.m mVarA = rVar.c().a();
        this.e = mVarA;
        bVar.j(mVarA);
        mVarA.a(this);
    }

    private void f() {
        this.f = false;
        this.d.invalidateSelf();
    }

    @Override // ie.f
    public void c(ie.e eVar, int i, List<ie.e> list, ie.e eVar2) {
        pe.j.k(eVar, i, list, eVar2, this);
    }

    @Override // ee.a.b
    public void g() {
        f();
    }

    @Override // de.c
    public String getName() {
        return this.b;
    }

    @Override // de.m
    public Path getPath() {
        if (this.f && !this.e.k()) {
            return this.a;
        }
        this.a.reset();
        if (this.c) {
            this.f = true;
            return this.a;
        }
        Path pathH = this.e.h();
        if (pathH == null) {
            return this.a;
        }
        this.a.set(pathH);
        this.a.setFillType(Path.FillType.EVEN_ODD);
        this.g.b(this.a);
        this.f = true;
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[SYNTHETIC] */
    @Override // de.c
    public void h(List<c> list, List<c> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == ke.t.a.SIMULTANEOUSLY) {
                    this.g.a(uVar);
                    uVar.c(this);
                } else if (!(cVar instanceof s)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    s sVar = (s) cVar;
                    sVar.a(this);
                    arrayList.add(sVar);
                }
            } else if (!(cVar instanceof s)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                s sVar2 = (s) cVar;
                sVar2.a(this);
                arrayList.add(sVar2);
            }
        }
        this.e.s(arrayList);
    }

    @Override // ie.f
    public <T> void i(T t, qe.c<T> cVar) {
        if (t == e0.P) {
            this.e.o(cVar);
        }
    }
}
