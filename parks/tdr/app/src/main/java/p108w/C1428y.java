package p108w;

import E.b;
import G.C0367y;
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
import p062m0.d;
import p098u.AbstractC1389j;
import p098u.C1401w;
import p112x.G;
import p117y.p;
import p117y.q;
import p122z.a;

/* JADX INFO: renamed from: w.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1428y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f20567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final b f20568g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f20569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f20570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1424u f20571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O f20572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1424u.c f20573e;

    public C1428y(o oVar, Size size, AbstractC1389j abstractC1389j, boolean z4, Size size2, int i5) {
        p.a();
        this.f20569a = oVar;
        this.f20570b = i.a.j(oVar).h();
        C1424u c1424u = new C1424u();
        this.f20571c = c1424u;
        Executor executorD0 = oVar.d0(a.c());
        Objects.requireNonNull(executorD0);
        O o5 = new O(executorD0, abstractC1389j != null ? new C0367y(abstractC1389j) : null);
        this.f20572d = o5;
        C1424u.c cVarM = C1424u.c.m(size, oVar.n(), i(), z4, oVar.c0(), size2, i5);
        this.f20573e = cVarM;
        o5.p(c1424u.q(cVarM));
    }

    private C1415k b(int i5, G g5, f0 f0Var, V v4) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(g5.hashCode());
        List<j> listA = g5.a();
        Objects.requireNonNull(listA);
        for (j jVar : listA) {
            i.a aVar = new i.a();
            aVar.u(this.f20570b.k());
            aVar.e(this.f20570b.g());
            aVar.a(f0Var.p());
            aVar.f(this.f20573e.k());
            aVar.s(l());
            if (ImageUtil.h(this.f20573e.d())) {
                if (f20568g.a()) {
                    aVar.d(i.f7469i, Integer.valueOf(f0Var.n()));
                }
                aVar.d(i.f7470j, Integer.valueOf(g(f0Var)));
            }
            aVar.e(jVar.a().g());
            aVar.g(strValueOf, Integer.valueOf(jVar.getId()));
            aVar.q(i5);
            aVar.c(this.f20573e.a());
            arrayList.add(aVar.h());
        }
        return new C1415k(arrayList, v4);
    }

    private G c() {
        G gY = this.f20569a.Y(C1401w.b());
        Objects.requireNonNull(gY);
        return gY;
    }

    private P d(int i5, G g5, f0 f0Var, V v4, f<Void> fVar) {
        return new P(g5, f0Var.m(), f0Var.i(), f0Var.n(), f0Var.k(), f0Var.o(), v4, fVar, i5);
    }

    private int i() {
        Integer num = (Integer) this.f20569a.g(o.f7507M, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f20569a.g(androidx.camera.core.impl.p.f7518l, null);
        return (num2 == null || num2.intValue() != 4101) ? 256 : 4101;
    }

    private boolean l() {
        return this.f20573e.h() != null;
    }

    public void a() {
        p.a();
        this.f20571c.m();
        this.f20572d.n();
    }

    d<C1415k, P> e(f0 f0Var, V v4, f<Void> fVar) {
        p.a();
        G gC = c();
        int i5 = f20567f;
        f20567f = i5 + 1;
        return new d<>(b(i5, gC, f0Var, v4), d(i5, gC, f0Var, v4, fVar));
    }

    public w.b f(Size size) {
        w.b bVarP = w.b.p(this.f20569a, size);
        bVarP.h(this.f20573e.k());
        if (this.f20573e.h() != null) {
            bVarP.u(this.f20573e.h());
        }
        return bVarP;
    }

    int g(f0 f0Var) {
        boolean z4 = f0Var.l() != null;
        boolean zH = q.h(f0Var.i(), this.f20573e.j());
        if (z4 && zH) {
            return f0Var.h() == 0 ? 100 : 95;
        }
        return f0Var.k();
    }

    public int h() {
        p.a();
        return this.f20571c.h();
    }

    void j(Z.b bVar) {
        p.a();
        this.f20573e.b().accept(bVar);
    }

    public void k(e.a aVar) {
        p.a();
        this.f20571c.p(aVar);
    }

    void m(P p5) {
        p.a();
        this.f20573e.i().accept(p5);
    }
}
