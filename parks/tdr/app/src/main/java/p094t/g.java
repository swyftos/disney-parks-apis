package p094t;

import A.n;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.concurrent.Executor;
import p061m.a;
import p066n.C1271t;

/* JADX INFO: compiled from: Camera2CameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1271t f19829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f19830d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    c.a<Void> f19833g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19827a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19828b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f19831e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.C0191a f19832f = new a.C0191a();

    public g(C1271t c1271t, Executor executor) {
        this.f19829c = c1271t;
        this.f19830d = executor;
    }

    public static /* synthetic */ Object a(final g gVar, final c.a aVar) {
        gVar.f19830d.execute(new Runnable() { // from class: t.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f19825a.q(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    public static /* synthetic */ Object b(final g gVar, final c.a aVar) {
        gVar.f19830d.execute(new Runnable() { // from class: t.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f19822a.q(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    private void h(j jVar) {
        synchronized (this.f19831e) {
            this.f19832f.d(jVar);
        }
    }

    private void k() {
        synchronized (this.f19831e) {
            this.f19832f = new a.C0191a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        c.a<Void> aVar = this.f19833g;
        if (aVar != null) {
            aVar.c(null);
            this.f19833g = null;
        }
    }

    private void m(Exception exc) {
        c.a<Void> aVar = this.f19833g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.f(exc);
            this.f19833g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(boolean z4) {
        if (this.f19827a == z4) {
            return;
        }
        this.f19827a = z4;
        if (!z4) {
            m(new CameraControl.OperationCanceledException("The camera control has became inactive."));
        } else if (this.f19828b) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(c.a<Void> aVar) {
        this.f19828b = true;
        m(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        this.f19833g = aVar;
        if (this.f19827a) {
            r();
        }
    }

    private void r() {
        this.f19829c.Z().b(new Runnable() { // from class: t.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f19824a.l();
            }
        }, this.f19830d);
        this.f19828b = false;
    }

    public f<Void> g(j jVar) {
        h(jVar);
        return n.s(c.a(new c.InterfaceC0083c() { // from class: t.a
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return g.a(this.f19818a, aVar);
            }
        }));
    }

    public void i(a.C0191a c0191a) {
        synchronized (this.f19831e) {
            c0191a.e(this.f19832f.a(), k.c.ALWAYS_OVERRIDE);
        }
    }

    public f<Void> j() {
        k();
        return n.s(c.a(new c.InterfaceC0083c() { // from class: t.c
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return g.b(this.f19821a, aVar);
            }
        }));
    }

    public a n() {
        a aVarC;
        synchronized (this.f19831e) {
            aVarC = this.f19832f.c();
        }
        return aVarC;
    }

    public void o(final boolean z4) {
        this.f19830d.execute(new Runnable() { // from class: t.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f19819a.p(z4);
            }
        });
    }
}
