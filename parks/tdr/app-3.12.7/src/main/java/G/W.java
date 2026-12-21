package G;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.camera.core.ProcessingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p261u.c0;
import p261u.n0;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: SurfaceProcessorNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S f2142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC5677z f2143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f2144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f2145d;

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    class a implements A.c<c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f2146a;

        a(N n10) {
            this.f2146a = n10;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (this.f2146a.t() == 2 && (th instanceof CancellationException)) {
                p261u.O.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            p261u.O.m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + a0.a(this.f2146a.t()), th);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(c0 c0Var) {
            p146l0.h.g(c0Var);
            try {
                W.this.f2142a.d(c0Var);
            } catch (ProcessingException e10) {
                p261u.O.d("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static abstract class b {
        public static b c(N n10, List<I.f> list) {
            return new C0800c(n10, list);
        }

        public abstract List<I.f> a();

        public abstract N b();
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static class c extends HashMap<I.f, N> {
    }

    public W(InterfaceC5677z interfaceC5677z, S s10) {
        this.f2143b = interfaceC5677z;
        this.f2142a = s10;
    }

    public static /* synthetic */ void b(Map map, n0.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int iB = hVar.b() - ((I.f) entry.getKey()).c();
            if (((I.f) entry.getKey()).g()) {
                iB = -iB;
            }
            ((N) entry.getValue()).z(p313y.q.u(iB), -1);
        }
    }

    public static /* synthetic */ void c(W w10) {
        c cVar = w10.f2144c;
        if (cVar != null) {
            Iterator<N> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(N n10, Map.Entry<I.f, N> entry) {
        N value = entry.getValue();
        A.n.j(value.j(entry.getKey().b(), c0.a.f(n10.s().e(), entry.getKey().a(), n10.u() ? this.f2143b : null, entry.getKey().c(), entry.getKey().g()), null), new a(value), p326z.a.d());
    }

    private void g(final N n10, Map<I.f, N> map) {
        for (final Map.Entry<I.f, N> entry : map.entrySet()) {
            d(n10, entry);
            entry.getValue().e(new Runnable() { // from class: G.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2137a.d(n10, entry);
                }
            });
        }
    }

    private void h(N n10) {
        try {
            this.f2142a.b(n10.k(this.f2143b));
        } catch (ProcessingException e10) {
            p261u.O.d("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    private N k(N n10, I.f fVar) {
        Rect rectP;
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix(n10.r());
        Matrix matrixE = p313y.q.e(new RectF(rectA), p313y.q.r(fVar.d()), iC, zG);
        matrix.postConcat(matrixE);
        p146l0.h.a(p313y.q.j(p313y.q.f(rectA, iC), fVar.d()));
        if (fVar.k()) {
            p146l0.h.b(fVar.a().contains(n10.n()), String.format("Output crop rect %s must contain input crop rect %s", fVar.a(), n10.n()));
            rectP = new Rect();
            RectF rectF = new RectF(n10.n());
            matrixE.mapRect(rectF);
            rectF.round(rectP);
        } else {
            rectP = p313y.q.p(fVar.d());
        }
        Rect rect = rectP;
        return new N(fVar.e(), fVar.b(), n10.s().g().e(fVar.d()).a(), matrix, false, rect, n10.q() - iC, -1, n10.w() != zG);
    }

    public S e() {
        return this.f2142a;
    }

    public void f() {
        this.f2142a.a();
        p313y.p.d(new Runnable() { // from class: G.V
            @Override // java.lang.Runnable
            public final void run() {
                W.c(this.f2141a);
            }
        });
    }

    void i(N n10, final Map<I.f, N> map) {
        n10.f(new p146l0.a() { // from class: G.U
            @Override // p146l0.a
            public final void accept(Object obj) {
                W.b(map, (n0.h) obj);
            }
        });
    }

    public c j(b bVar) {
        p313y.p.a();
        this.f2145d = bVar;
        this.f2144c = new c();
        N nB = bVar.b();
        for (I.f fVar : bVar.a()) {
            this.f2144c.put(fVar, k(nB, fVar));
        }
        h(nB);
        g(nB, this.f2144c);
        i(nB, this.f2144c);
        return this.f2144c;
    }
}
