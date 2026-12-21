package H;

import G.N;
import G.S;
import G.a0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ProcessingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p261u.O;
import p261u.c0;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S f2441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC5677z f2442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InterfaceC5677z f2443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f2444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f2445e;

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    class a implements A.c<c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f2446a;

        a(N n10) {
            this.f2446a = n10;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (this.f2446a.t() == 2 && (th instanceof CancellationException)) {
                O.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            O.m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + a0.a(this.f2446a.t()), th);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(c0 c0Var) {
            p146l0.h.g(c0Var);
            try {
                r.this.f2441a.d(c0Var);
            } catch (ProcessingException e10) {
                O.d("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static abstract class b {
        public static b d(N n10, N n11, List<d> list) {
            return new H.b(n10, n11, list);
        }

        public abstract List<d> a();

        public abstract N b();

        public abstract N c();
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static class c extends HashMap<d, N> {
    }

    public r(InterfaceC5677z interfaceC5677z, InterfaceC5677z interfaceC5677z2, S s10) {
        this.f2442b = interfaceC5677z;
        this.f2443c = interfaceC5677z2;
        this.f2441a = s10;
    }

    public static /* synthetic */ void a(r rVar) {
        c cVar = rVar.f2444d;
        if (cVar != null) {
            Iterator<N> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(InterfaceC5677z interfaceC5677z, InterfaceC5677z interfaceC5677z2, N n10, N n11, Map.Entry<d, N> entry) {
        N value = entry.getValue();
        Size sizeE = n10.s().e();
        Rect rectA = entry.getKey().a().a();
        if (!n10.u()) {
            interfaceC5677z = null;
        }
        c0.a aVarF = c0.a.f(sizeE, rectA, interfaceC5677z, entry.getKey().a().c(), entry.getKey().a().g());
        Size sizeE2 = n11.s().e();
        Rect rectA2 = entry.getKey().b().a();
        if (!n11.u()) {
            interfaceC5677z2 = null;
        }
        A.n.j(value.j(entry.getKey().a().b(), aVarF, c0.a.f(sizeE2, rectA2, interfaceC5677z2, entry.getKey().b().c(), entry.getKey().b().g())), new a(value), p326z.a.d());
    }

    private void e(InterfaceC5677z interfaceC5677z, InterfaceC5677z interfaceC5677z2, N n10, N n11, Map<d, N> map) {
        for (final Map.Entry<d, N> entry : map.entrySet()) {
            final r rVar = this;
            final InterfaceC5677z interfaceC5677z3 = interfaceC5677z;
            final InterfaceC5677z interfaceC5677z4 = interfaceC5677z2;
            final N n12 = n10;
            final N n13 = n11;
            rVar.c(interfaceC5677z3, interfaceC5677z4, n12, n13, entry);
            entry.getValue().e(new Runnable() { // from class: H.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2435a.c(interfaceC5677z3, interfaceC5677z4, n12, n13, entry);
                }
            });
            this = rVar;
            interfaceC5677z = interfaceC5677z3;
            interfaceC5677z2 = interfaceC5677z4;
            n10 = n12;
            n11 = n13;
        }
    }

    private void f(InterfaceC5677z interfaceC5677z, N n10, Map<d, N> map, boolean z10) {
        try {
            this.f2441a.b(n10.l(interfaceC5677z, z10));
        } catch (ProcessingException e10) {
            O.d("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    private N h(N n10, I.f fVar) {
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix();
        p146l0.h.a(p313y.q.j(p313y.q.f(rectA, iC), fVar.d()));
        Rect rectP = p313y.q.p(fVar.d());
        return new N(fVar.e(), fVar.b(), n10.s().g().e(fVar.d()).a(), matrix, false, rectP, n10.q() - iC, -1, n10.w() != zG);
    }

    public void d() {
        this.f2441a.a();
        p313y.p.d(new Runnable() { // from class: H.p
            @Override // java.lang.Runnable
            public final void run() {
                r.a(this.f2434a);
            }
        });
    }

    public c g(b bVar) {
        p313y.p.a();
        this.f2445e = bVar;
        this.f2444d = new c();
        N nB = this.f2445e.b();
        N nC = this.f2445e.c();
        for (d dVar : this.f2445e.a()) {
            this.f2444d.put(dVar, h(nB, dVar.a()));
        }
        f(this.f2442b, nB, this.f2444d, true);
        f(this.f2443c, nC, this.f2444d, false);
        e(this.f2442b, this.f2443c, nB, nC, this.f2444d);
        return this.f2444d;
    }
}
