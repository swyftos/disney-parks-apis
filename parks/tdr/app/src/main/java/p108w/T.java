package p108w;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.Objects;
import p062m0.h;
import p098u.G;
import p117y.p;

/* JADX INFO: compiled from: RequestWithCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class T implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f20473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0.a f20474b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Void> f20477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.a<Void> f20478f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f<Void> f20481i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20479g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20480h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f<Void> f20475c = c.a(new c.InterfaceC0083c() { // from class: w.Q
        @Override // androidx.concurrent.futures.c.InterfaceC0083c
        public final Object a(c.a aVar) {
            return T.i(this.f20471a, aVar);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f<Void> f20476d = c.a(new c.InterfaceC0083c() { // from class: w.S
        @Override // androidx.concurrent.futures.c.InterfaceC0083c
        public final Object a(c.a aVar) {
            return T.j(this.f20472a, aVar);
        }
    });

    T(f0 f0Var, f0.a aVar) {
        this.f20473a = f0Var;
        this.f20474b = aVar;
    }

    public static /* synthetic */ Object i(T t5, c.a aVar) {
        t5.f20477e = aVar;
        return "CaptureCompleteFuture";
    }

    public static /* synthetic */ Object j(T t5, c.a aVar) {
        t5.f20478f = aVar;
        return "RequestCompleteFuture";
    }

    private void k(ImageCaptureException imageCaptureException) {
        p.a();
        this.f20479g = true;
        f<Void> fVar = this.f20481i;
        Objects.requireNonNull(fVar);
        fVar.cancel(true);
        this.f20477e.f(imageCaptureException);
        this.f20478f.c(null);
    }

    private void n() {
        h.j(this.f20475c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    private void q() {
        h.j(!this.f20476d.isDone(), "The callback can only complete once.");
        this.f20478f.c(null);
    }

    private void r(ImageCaptureException imageCaptureException) {
        p.a();
        this.f20473a.r(imageCaptureException);
    }

    @Override // p108w.V
    public void a(Bitmap bitmap) {
        p.a();
        if (this.f20479g) {
            return;
        }
        this.f20473a.s(bitmap);
    }

    @Override // p108w.V
    public void b() {
        p.a();
        if (this.f20479g || this.f20480h) {
            return;
        }
        this.f20480h = true;
        this.f20473a.j();
        G.f fVarL = this.f20473a.l();
        if (fVarL != null) {
            fVarL.b();
        }
    }

    @Override // p108w.V
    public void c(ImageCaptureException imageCaptureException) {
        p.a();
        if (this.f20479g) {
            return;
        }
        n();
        q();
        r(imageCaptureException);
    }

    @Override // p108w.V
    public void d(n nVar) {
        p.a();
        if (this.f20479g) {
            nVar.close();
            return;
        }
        n();
        q();
        this.f20473a.t(nVar);
    }

    @Override // p108w.V
    public boolean e() {
        return this.f20479g;
    }

    @Override // p108w.V
    public void f(ImageCaptureException imageCaptureException) {
        p.a();
        if (this.f20479g) {
            return;
        }
        boolean zF = this.f20473a.f();
        if (!zF) {
            r(imageCaptureException);
        }
        q();
        this.f20477e.f(imageCaptureException);
        if (zF) {
            this.f20474b.a(this.f20473a);
        }
    }

    @Override // p108w.V
    public void g() {
        p.a();
        if (this.f20479g) {
            return;
        }
        if (!this.f20480h) {
            b();
        }
        this.f20477e.c(null);
    }

    @Override // p108w.V
    public void h(G.h hVar) {
        p.a();
        if (this.f20479g) {
            return;
        }
        n();
        q();
        this.f20473a.u(hVar);
    }

    void l(ImageCaptureException imageCaptureException) {
        p.a();
        if (this.f20476d.isDone()) {
            return;
        }
        k(imageCaptureException);
        r(imageCaptureException);
    }

    void m() {
        p.a();
        if (this.f20476d.isDone()) {
            return;
        }
        k(new ImageCaptureException(3, "The request is aborted silently and retried.", null));
        this.f20474b.a(this.f20473a);
    }

    f<Void> o() {
        p.a();
        return this.f20475c;
    }

    @Override // p108w.V
    public void onCaptureProcessProgressed(int i5) {
        p.a();
        if (this.f20479g) {
            return;
        }
        this.f20473a.q(i5);
    }

    f<Void> p() {
        p.a();
        return this.f20476d;
    }

    public void s(f<Void> fVar) {
        p.a();
        h.j(this.f20481i == null, "CaptureRequestFuture can only be set once.");
        this.f20481i = fVar;
    }
}
