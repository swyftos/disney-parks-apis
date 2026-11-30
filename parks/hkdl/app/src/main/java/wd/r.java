package wd;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class r implements m, xd.a.b, k {
    private final String b;
    private final boolean c;
    private final com.airbnb.lottie.p d;
    private final xd.m e;
    private boolean f;
    private final Path a = new Path();
    private final b g = new b();

    public r(com.airbnb.lottie.p pVar, ee.b bVar, de.r rVar) {
        this.b = rVar.b();
        this.c = rVar.d();
        this.d = pVar;
        xd.m mVarJ = rVar.c().j();
        this.e = mVarJ;
        bVar.j(mVarJ);
        mVarJ.a(this);
    }

    private void c() {
        this.f = false;
        this.d.invalidateSelf();
    }

    @Override // xd.a.b
    public void d() {
        c();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0039 A[SYNTHETIC] */
    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == de.t.a.SIMULTANEOUSLY) {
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

    @Override // be.f
    public void f(be.e eVar, int i, List<be.e> list, be.e eVar2) {
        ie.j.k(eVar, i, list, eVar2, this);
    }

    @Override // wd.c
    public String getName() {
        return this.b;
    }

    @Override // wd.m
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

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        if (t == e0.P) {
            this.e.o(cVar);
        }
    }
}
