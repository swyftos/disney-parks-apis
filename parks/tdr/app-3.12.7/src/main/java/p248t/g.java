package p248t;

import A.n;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.concurrent.Executor;
import p158m.a;
import p171n.C4617t;

/* JADX INFO: compiled from: Camera2CameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C4617t f51706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f51707d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    c.a<Void> f51710g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f51704a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f51705b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f51708e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a.C0445a f51709f = new a.C0445a();

    public g(C4617t c4617t, Executor executor) {
        this.f51706c = c4617t;
        this.f51707d = executor;
    }

    public static /* synthetic */ Object a(final g gVar, final c.a aVar) {
        gVar.f51707d.execute(new Runnable() { // from class: t.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f51702a.q(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    public static /* synthetic */ Object b(final g gVar, final c.a aVar) {
        gVar.f51707d.execute(new Runnable() { // from class: t.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f51699a.q(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    private void h(j jVar) {
        synchronized (this.f51708e) {
            this.f51709f.d(jVar);
        }
    }

    private void k() {
        synchronized (this.f51708e) {
            this.f51709f = new a.C0445a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        c.a<Void> aVar = this.f51710g;
        if (aVar != null) {
            aVar.c(null);
            this.f51710g = null;
        }
    }

    private void m(Exception exc) {
        c.a<Void> aVar = this.f51710g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.f(exc);
            this.f51710g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(boolean z10) {
        if (this.f51704a == z10) {
            return;
        }
        this.f51704a = z10;
        if (!z10) {
            m(new CameraControl.OperationCanceledException("The camera control has became inactive."));
        } else if (this.f51705b) {
            r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(c.a<Void> aVar) {
        this.f51705b = true;
        m(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        this.f51710g = aVar;
        if (this.f51704a) {
            r();
        }
    }

    private void r() {
        this.f51706c.Z().i(new Runnable() { // from class: t.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f51701a.l();
            }
        }, this.f51707d);
        this.f51705b = false;
    }

    public f<Void> g(j jVar) {
        h(jVar);
        return n.s(c.a(new c.InterfaceC0199c() { // from class: t.a
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return g.a(this.f51695a, aVar);
            }
        }));
    }

    public void i(a.C0445a c0445a) {
        synchronized (this.f51708e) {
            c0445a.e(this.f51709f.a(), k.c.ALWAYS_OVERRIDE);
        }
    }

    public f<Void> j() {
        k();
        return n.s(c.a(new c.InterfaceC0199c() { // from class: t.c
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return g.b(this.f51698a, aVar);
            }
        }));
    }

    public a n() {
        a aVarC;
        synchronized (this.f51708e) {
            aVarC = this.f51709f.c();
        }
        return aVarC;
    }

    public void o(final boolean z10) {
        this.f51707d.execute(new Runnable() { // from class: t.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f51696a.p(z10);
            }
        });
    }
}
