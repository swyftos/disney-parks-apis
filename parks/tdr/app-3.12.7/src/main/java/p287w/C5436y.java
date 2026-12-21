package p287w;

import E.b;
import G.C0821y;
import android.util.Size;
import androidx.camera.core.e;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.j;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.utils.ImageUtil;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p146l0.d;
import p261u.AbstractC5138j;
import p261u.C5150w;
import p300x.G;
import p313y.p;
import p313y.q;
import p326z.a;

/* JADX INFO: renamed from: w.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C5436y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f57882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final b f57883g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f57884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f57885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C5432u f57886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O f57887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C5432u.c f57888e;

    public C5436y(o oVar, Size size, AbstractC5138j abstractC5138j, boolean z10, Size size2, int i10) {
        p.a();
        this.f57884a = oVar;
        this.f57885b = i.a.j(oVar).h();
        C5432u c5432u = new C5432u();
        this.f57886c = c5432u;
        Executor executorD0 = oVar.d0(a.c());
        Objects.requireNonNull(executorD0);
        O o10 = new O(executorD0, abstractC5138j != null ? new C0821y(abstractC5138j) : null);
        this.f57887d = o10;
        C5432u.c cVarM = C5432u.c.m(size, oVar.n(), i(), z10, oVar.c0(), size2, i10);
        this.f57888e = cVarM;
        o10.p(c5432u.q(cVarM));
    }

    private C5423k b(int i10, G g10, f0 f0Var, V v10) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(g10.hashCode());
        List<j> listA = g10.a();
        Objects.requireNonNull(listA);
        for (j jVar : listA) {
            i.a aVar = new i.a();
            aVar.u(this.f57885b.k());
            aVar.e(this.f57885b.g());
            aVar.a(f0Var.p());
            aVar.f(this.f57888e.k());
            aVar.s(l());
            if (ImageUtil.h(this.f57888e.d())) {
                if (f57883g.a()) {
                    aVar.d(i.f16821i, Integer.valueOf(f0Var.n()));
                }
                aVar.d(i.f16822j, Integer.valueOf(g(f0Var)));
            }
            aVar.e(jVar.a().g());
            aVar.g(strValueOf, Integer.valueOf(jVar.getId()));
            aVar.q(i10);
            aVar.c(this.f57888e.a());
            arrayList.add(aVar.h());
        }
        return new C5423k(arrayList, v10);
    }

    private G c() {
        G gY = this.f57884a.Y(C5150w.b());
        Objects.requireNonNull(gY);
        return gY;
    }

    private P d(int i10, G g10, f0 f0Var, V v10, f<Void> fVar) {
        return new P(g10, f0Var.m(), f0Var.i(), f0Var.n(), f0Var.k(), f0Var.o(), v10, fVar, i10);
    }

    private int i() {
        Integer num = (Integer) this.f57884a.g(o.f16859M, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f57884a.g(androidx.camera.core.impl.p.f16870l, null);
        return (num2 == null || num2.intValue() != 4101) ? 256 : 4101;
    }

    private boolean l() {
        return this.f57888e.h() != null;
    }

    public void a() {
        p.a();
        this.f57886c.m();
        this.f57887d.n();
    }

    d<C5423k, P> e(f0 f0Var, V v10, f<Void> fVar) {
        p.a();
        G gC = c();
        int i10 = f57882f;
        f57882f = i10 + 1;
        return new d<>(b(i10, gC, f0Var, v10), d(i10, gC, f0Var, v10, fVar));
    }

    public w.b f(Size size) {
        w.b bVarP = w.b.p(this.f57884a, size);
        bVarP.h(this.f57888e.k());
        if (this.f57888e.h() != null) {
            bVarP.u(this.f57888e.h());
        }
        return bVarP;
    }

    int g(f0 f0Var) {
        boolean z10 = f0Var.l() != null;
        boolean zH = q.h(f0Var.i(), this.f57888e.j());
        if (z10 && zH) {
            return f0Var.h() == 0 ? 100 : 95;
        }
        return f0Var.k();
    }

    public int h() {
        p.a();
        return this.f57886c.h();
    }

    void j(Z.b bVar) {
        p.a();
        this.f57888e.b().accept(bVar);
    }

    public void k(e.a aVar) {
        p.a();
        this.f57886c.p(aVar);
    }

    void m(P p10) {
        p.a();
        this.f57888e.i().accept(p10);
    }
}
