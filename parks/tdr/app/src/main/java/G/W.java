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
import p098u.c0;
import p098u.n0;
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: SurfaceProcessorNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S f1001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC1464z f1002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f1003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f1004d;

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    class a implements A.c<c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f1005a;

        a(N n5) {
            this.f1005a = n5;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (this.f1005a.t() == 2 && (th instanceof CancellationException)) {
                p098u.O.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            p098u.O.m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + a0.a(this.f1005a.t()), th);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(c0 c0Var) {
            p062m0.h.g(c0Var);
            try {
                W.this.f1001a.d(c0Var);
            } catch (ProcessingException e5) {
                p098u.O.d("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e5);
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static abstract class b {
        public static b c(N n5, List<I.f> list) {
            return new C0346c(n5, list);
        }

        public abstract List<I.f> a();

        public abstract N b();
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static class c extends HashMap<I.f, N> {
    }

    public W(InterfaceC1464z interfaceC1464z, S s5) {
        this.f1002b = interfaceC1464z;
        this.f1001a = s5;
    }

    public static /* synthetic */ void b(Map map, n0.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int iB = hVar.b() - ((I.f) entry.getKey()).c();
            if (((I.f) entry.getKey()).g()) {
                iB = -iB;
            }
            ((N) entry.getValue()).z(p117y.q.u(iB), -1);
        }
    }

    public static /* synthetic */ void c(W w4) {
        c cVar = w4.f1003c;
        if (cVar != null) {
            Iterator<N> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(N n5, Map.Entry<I.f, N> entry) {
        N value = entry.getValue();
        A.n.j(value.j(entry.getKey().b(), c0.a.f(n5.s().e(), entry.getKey().a(), n5.u() ? this.f1002b : null, entry.getKey().c(), entry.getKey().g()), null), new a(value), p122z.a.d());
    }

    private void g(final N n5, Map<I.f, N> map) {
        for (final Map.Entry<I.f, N> entry : map.entrySet()) {
            d(n5, entry);
            entry.getValue().e(new Runnable() { // from class: G.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f996a.d(n5, entry);
                }
            });
        }
    }

    private void h(N n5) {
        try {
            this.f1001a.b(n5.k(this.f1002b));
        } catch (ProcessingException e5) {
            p098u.O.d("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e5);
        }
    }

    private N k(N n5, I.f fVar) {
        Rect rectP;
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix(n5.r());
        Matrix matrixE = p117y.q.e(new RectF(rectA), p117y.q.r(fVar.d()), iC, zG);
        matrix.postConcat(matrixE);
        p062m0.h.a(p117y.q.j(p117y.q.f(rectA, iC), fVar.d()));
        if (fVar.k()) {
            p062m0.h.b(fVar.a().contains(n5.n()), String.format("Output crop rect %s must contain input crop rect %s", fVar.a(), n5.n()));
            rectP = new Rect();
            RectF rectF = new RectF(n5.n());
            matrixE.mapRect(rectF);
            rectF.round(rectP);
        } else {
            rectP = p117y.q.p(fVar.d());
        }
        Rect rect = rectP;
        return new N(fVar.e(), fVar.b(), n5.s().g().e(fVar.d()).a(), matrix, false, rect, n5.q() - iC, -1, n5.w() != zG);
    }

    public S e() {
        return this.f1001a;
    }

    public void f() {
        this.f1001a.a();
        p117y.p.d(new Runnable() { // from class: G.V
            @Override // java.lang.Runnable
            public final void run() {
                W.c(this.f1000a);
            }
        });
    }

    void i(N n5, final Map<I.f, N> map) {
        n5.f(new p062m0.a() { // from class: G.U
            @Override // p062m0.a
            public final void accept(Object obj) {
                W.b(map, (n0.h) obj);
            }
        });
    }

    public c j(b bVar) {
        p117y.p.a();
        this.f1004d = bVar;
        this.f1003c = new c();
        N nB = bVar.b();
        for (I.f fVar : bVar.a()) {
            this.f1003c.put(fVar, k(nB, fVar));
        }
        h(nB);
        g(nB, this.f1003c);
        i(nB, this.f1003c);
        return this.f1003c;
    }
}
