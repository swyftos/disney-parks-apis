package p199p2;

import A2.c;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p173n2.j;
import p212q2.a;
import p238s2.e;
import p264u2.q;
import p329z2.g;

/* JADX INFO: compiled from: EllipseContent.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f implements m, a.b, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f49871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.a f49872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a<?, PointF> f49873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<?, PointF> f49874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p264u2.a f49875f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f49877h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f49870a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f49876g = new b();

    public f(com.airbnb.lottie.a aVar, p277v2.a aVar2, p264u2.a aVar3) {
        this.f49871b = aVar3.b();
        this.f49872c = aVar;
        a<PointF, PointF> aVarA = aVar3.d().a();
        this.f49873d = aVarA;
        a<PointF, PointF> aVarA2 = aVar3.c().a();
        this.f49874e = aVarA2;
        this.f49875f = aVar3;
        aVar2.i(aVarA);
        aVar2.i(aVarA2);
        aVarA.a(this);
        aVarA2.a(this);
    }

    private void f() {
        this.f49877h = false;
        this.f49872c.invalidateSelf();
    }

    @Override // q2.a.b
    public void a() {
        f();
    }

    @Override // p199p2.c
    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof s) {
                s sVar = (s) cVar;
                if (sVar.i() == q.a.SIMULTANEOUSLY) {
                    this.f49876g.a(sVar);
                    sVar.c(this);
                }
            }
        }
    }

    @Override // p238s2.f
    public void c(e eVar, int i10, List<e> list, e eVar2) {
        g.m(eVar, i10, list, eVar2, this);
    }

    @Override // p238s2.f
    public <T> void d(T t10, c<T> cVar) {
        if (t10 == j.f48795i) {
            this.f49873d.n(cVar);
        } else if (t10 == j.f48798l) {
            this.f49874e.n(cVar);
        }
    }

    @Override // p199p2.c
    public String getName() {
        return this.f49871b;
    }

    @Override // p199p2.m
    public Path getPath() {
        if (this.f49877h) {
            return this.f49870a;
        }
        this.f49870a.reset();
        if (this.f49875f.e()) {
            this.f49877h = true;
            return this.f49870a;
        }
        PointF pointFH = this.f49873d.h();
        float f10 = pointFH.x / 2.0f;
        float f11 = pointFH.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = 0.55228f * f11;
        this.f49870a.reset();
        if (this.f49875f.f()) {
            float f14 = -f11;
            this.f49870a.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            this.f49870a.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            this.f49870a.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            this.f49870a.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            this.f49870a.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            this.f49870a.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            this.f49870a.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            this.f49870a.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            this.f49870a.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            this.f49870a.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointFH2 = this.f49874e.h();
        this.f49870a.offset(pointFH2.x, pointFH2.y);
        this.f49870a.close();
        this.f49876g.b(this.f49870a);
        this.f49877h = true;
        return this.f49870a;
    }
}
