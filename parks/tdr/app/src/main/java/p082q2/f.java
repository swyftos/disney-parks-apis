package p082q2;

import A2.g;
import B2.c;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p072o2.j;
import p087r2.a;
import p097t2.e;
import p106v2.q;

/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.a f19435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a<?, PointF> f19436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, PointF> f19437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p106v2.a f19438f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19440h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f19433a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f19439g = new b();

    public f(com.airbnb.lottie.a aVar, p110w2.a aVar2, p106v2.a aVar3) {
        this.f19434b = aVar3.b();
        this.f19435c = aVar;
        a<PointF, PointF> aVarA = aVar3.d().a();
        this.f19436d = aVarA;
        a<PointF, PointF> aVarA2 = aVar3.c().a();
        this.f19437e = aVarA2;
        this.f19438f = aVar3;
        aVar2.i(aVarA);
        aVar2.i(aVarA2);
        aVarA.a(this);
        aVarA2.a(this);
    }

    private void f() {
        this.f19440h = false;
        this.f19435c.invalidateSelf();
    }

    @Override // r2.a.b
    public void a() {
        f();
    }

    @Override // p082q2.c
    public void b(List<c> list, List<c> list2) {
        for (int i5 = 0; i5 < list.size(); i5++) {
            c cVar = list.get(i5);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == q.a.SIMULTANEOUSLY) {
                    this.f19439g.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p097t2.f
    public <T> void c(T t5, c<T> cVar) {
        if (t5 == j.f19201i) {
            this.f19436d.n(cVar);
        } else if (t5 == j.f19204l) {
            this.f19437e.n(cVar);
        }
    }

    @Override // p097t2.f
    public void d(e eVar, int i5, List<e> list, e eVar2) {
        g.m(eVar, i5, list, eVar2, this);
    }

    @Override // p082q2.c
    public String getName() {
        return this.f19434b;
    }

    @Override // p082q2.m
    public Path getPath() {
        if (this.f19440h) {
            return this.f19433a;
        }
        this.f19433a.reset();
        if (this.f19438f.e()) {
            this.f19440h = true;
            return this.f19433a;
        }
        PointF pointFH = this.f19436d.h();
        float f5 = pointFH.x / 2.0f;
        float f6 = pointFH.y / 2.0f;
        float f7 = f5 * 0.55228f;
        float f8 = 0.55228f * f6;
        this.f19433a.reset();
        if (this.f19438f.f()) {
            float f9 = -f6;
            this.f19433a.moveTo(0.0f, f9);
            float f10 = 0.0f - f7;
            float f11 = -f5;
            float f12 = 0.0f - f8;
            this.f19433a.cubicTo(f10, f9, f11, f12, f11, 0.0f);
            float f13 = f8 + 0.0f;
            this.f19433a.cubicTo(f11, f13, f10, f6, 0.0f, f6);
            float f14 = f7 + 0.0f;
            this.f19433a.cubicTo(f14, f6, f5, f13, f5, 0.0f);
            this.f19433a.cubicTo(f5, f12, f14, f9, 0.0f, f9);
        } else {
            float f15 = -f6;
            this.f19433a.moveTo(0.0f, f15);
            float f16 = f7 + 0.0f;
            float f17 = 0.0f - f8;
            this.f19433a.cubicTo(f16, f15, f5, f17, f5, 0.0f);
            float f18 = f8 + 0.0f;
            this.f19433a.cubicTo(f5, f18, f16, f6, 0.0f, f6);
            float f19 = 0.0f - f7;
            float f20 = -f5;
            this.f19433a.cubicTo(f19, f6, f20, f18, f20, 0.0f);
            this.f19433a.cubicTo(f20, f17, f19, f15, 0.0f, f15);
        }
        PointF pointFH2 = this.f19437e.h();
        this.f19433a.offset(pointFH2.x, pointFH2.y);
        this.f19433a.close();
        this.f19439g.b(this.f19433a);
        this.f19440h = true;
        return this.f19433a;
    }
}
