package wd;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import ud.e0;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class f implements m, xd.a.b, k {
    private final String b;
    private final com.airbnb.lottie.p c;
    private final xd.a<?, PointF> d;
    private final xd.a<?, PointF> e;
    private final de.b f;
    private boolean h;
    private final Path a = new Path();
    private final b g = new b();

    public f(com.airbnb.lottie.p pVar, ee.b bVar, de.b bVar2) {
        this.b = bVar2.b();
        this.c = pVar;
        xd.a<PointF, PointF> aVarJ = bVar2.d().j();
        this.d = aVarJ;
        xd.a<PointF, PointF> aVarJ2 = bVar2.c().j();
        this.e = aVarJ2;
        this.f = bVar2;
        bVar.j(aVarJ);
        bVar.j(aVarJ2);
        aVarJ.a(this);
        aVarJ2.a(this);
    }

    private void c() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // xd.a.b
    public void d() {
        c();
    }

    @Override // wd.c
    public void e(List<c> list, List<c> list2) {
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.k() == de.t.a.SIMULTANEOUSLY) {
                    this.g.a(uVar);
                    uVar.c(this);
                }
            }
        }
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
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        if (this.f.e()) {
            this.h = true;
            return this.a;
        }
        PointF pointFH = this.d.h();
        float f = pointFH.x / 2.0f;
        float f2 = pointFH.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.a.reset();
        if (this.f.f()) {
            float f5 = -f2;
            this.a.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.a.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.a.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.a.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.a.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.a.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.a.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.a.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.a.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.a.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFH2 = this.e.h();
        this.a.offset(pointFH2.x, pointFH2.y);
        this.a.close();
        this.g.b(this.a);
        this.h = true;
        return this.a;
    }

    @Override // be.f
    public <T> void h(T t, je.c<T> cVar) {
        if (t == e0.k) {
            this.d.o(cVar);
        } else if (t == e0.n) {
            this.e.o(cVar);
        }
    }
}
