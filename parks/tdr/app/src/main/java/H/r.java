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
import p098u.O;
import p098u.c0;
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final S f1164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC1464z f1165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InterfaceC1464z f1166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f1167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f1168e;

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    class a implements A.c<c0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ N f1169a;

        a(N n5) {
            this.f1169a = n5;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (this.f1169a.t() == 2 && (th instanceof CancellationException)) {
                O.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            O.m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + a0.a(this.f1169a.t()), th);
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(c0 c0Var) {
            p062m0.h.g(c0Var);
            try {
                r.this.f1164a.d(c0Var);
            } catch (ProcessingException e5) {
                O.d("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e5);
            }
        }
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static abstract class b {
        public static b d(N n5, N n6, List<d> list) {
            return new H.b(n5, n6, list);
        }

        public abstract List<d> a();

        public abstract N b();

        public abstract N c();
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static class c extends HashMap<d, N> {
    }

    public r(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, S s5) {
        this.f1165b = interfaceC1464z;
        this.f1166c = interfaceC1464z2;
        this.f1164a = s5;
    }

    public static /* synthetic */ void a(r rVar) {
        c cVar = rVar.f1167d;
        if (cVar != null) {
            Iterator<N> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, N n5, N n6, Map.Entry<d, N> entry) {
        N value = entry.getValue();
        Size sizeE = n5.s().e();
        Rect rectA = entry.getKey().a().a();
        if (!n5.u()) {
            interfaceC1464z = null;
        }
        c0.a aVarF = c0.a.f(sizeE, rectA, interfaceC1464z, entry.getKey().a().c(), entry.getKey().a().g());
        Size sizeE2 = n6.s().e();
        Rect rectA2 = entry.getKey().b().a();
        if (!n6.u()) {
            interfaceC1464z2 = null;
        }
        A.n.j(value.j(entry.getKey().a().b(), aVarF, c0.a.f(sizeE2, rectA2, interfaceC1464z2, entry.getKey().b().c(), entry.getKey().b().g())), new a(value), p122z.a.d());
    }

    private void e(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, N n5, N n6, Map<d, N> map) {
        for (final Map.Entry<d, N> entry : map.entrySet()) {
            final r rVar = this;
            final InterfaceC1464z interfaceC1464z3 = interfaceC1464z;
            final InterfaceC1464z interfaceC1464z4 = interfaceC1464z2;
            final N n7 = n5;
            final N n8 = n6;
            rVar.c(interfaceC1464z3, interfaceC1464z4, n7, n8, entry);
            entry.getValue().e(new Runnable() { // from class: H.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1158a.c(interfaceC1464z3, interfaceC1464z4, n7, n8, entry);
                }
            });
            this = rVar;
            interfaceC1464z = interfaceC1464z3;
            interfaceC1464z2 = interfaceC1464z4;
            n5 = n7;
            n6 = n8;
        }
    }

    private void f(InterfaceC1464z interfaceC1464z, N n5, Map<d, N> map, boolean z4) {
        try {
            this.f1164a.b(n5.l(interfaceC1464z, z4));
        } catch (ProcessingException e5) {
            O.d("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e5);
        }
    }

    private N h(N n5, I.f fVar) {
        Rect rectA = fVar.a();
        int iC = fVar.c();
        boolean zG = fVar.g();
        Matrix matrix = new Matrix();
        p062m0.h.a(p117y.q.j(p117y.q.f(rectA, iC), fVar.d()));
        Rect rectP = p117y.q.p(fVar.d());
        return new N(fVar.e(), fVar.b(), n5.s().g().e(fVar.d()).a(), matrix, false, rectP, n5.q() - iC, -1, n5.w() != zG);
    }

    public void d() {
        this.f1164a.a();
        p117y.p.d(new Runnable() { // from class: H.p
            @Override // java.lang.Runnable
            public final void run() {
                r.a(this.f1157a);
            }
        });
    }

    public c g(b bVar) {
        p117y.p.a();
        this.f1168e = bVar;
        this.f1167d = new c();
        N nB = this.f1168e.b();
        N nC = this.f1168e.c();
        for (d dVar : this.f1168e.a()) {
            this.f1167d.put(dVar, h(nB, dVar.a()));
        }
        f(this.f1165b, nB, this.f1167d, true);
        f(this.f1166c, nC, this.f1167d, false);
        e(this.f1165b, this.f1166c, nB, nC, this.f1167d);
        return this.f1167d;
    }
}
