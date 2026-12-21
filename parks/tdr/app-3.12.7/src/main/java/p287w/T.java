package p287w;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.Objects;
import p146l0.h;
import p261u.G;
import p313y.p;

/* JADX INFO: compiled from: RequestWithCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class T implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f57788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0.a f57789b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Void> f57792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c.a<Void> f57793f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f<Void> f57796i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f57794g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f57795h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f<Void> f57790c = c.a(new c.InterfaceC0199c() { // from class: w.Q
        @Override // androidx.concurrent.futures.c.InterfaceC0199c
        public final Object a(c.a aVar) {
            return T.i(this.f57786a, aVar);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f<Void> f57791d = c.a(new c.InterfaceC0199c() { // from class: w.S
        @Override // androidx.concurrent.futures.c.InterfaceC0199c
        public final Object a(c.a aVar) {
            return T.j(this.f57787a, aVar);
        }
    });

    T(f0 f0Var, f0.a aVar) {
        this.f57788a = f0Var;
        this.f57789b = aVar;
    }

    public static /* synthetic */ Object i(T t10, c.a aVar) {
        t10.f57792e = aVar;
        return "CaptureCompleteFuture";
    }

    public static /* synthetic */ Object j(T t10, c.a aVar) {
        t10.f57793f = aVar;
        return "RequestCompleteFuture";
    }

    private void k(ImageCaptureException imageCaptureException) {
        p.a();
        this.f57794g = true;
        f<Void> fVar = this.f57796i;
        Objects.requireNonNull(fVar);
        fVar.cancel(true);
        this.f57792e.f(imageCaptureException);
        this.f57793f.c(null);
    }

    private void n() {
        h.j(this.f57790c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    private void q() {
        h.j(!this.f57791d.isDone(), "The callback can only complete once.");
        this.f57793f.c(null);
    }

    private void r(ImageCaptureException imageCaptureException) {
        p.a();
        this.f57788a.r(imageCaptureException);
    }

    @Override // p287w.V
    public void a(Bitmap bitmap) {
        p.a();
        if (this.f57794g) {
            return;
        }
        this.f57788a.s(bitmap);
    }

    @Override // p287w.V
    public void b() {
        p.a();
        if (this.f57794g || this.f57795h) {
            return;
        }
        this.f57795h = true;
        this.f57788a.j();
        G.f fVarL = this.f57788a.l();
        if (fVarL != null) {
            fVarL.b();
        }
    }

    @Override // p287w.V
    public void c(ImageCaptureException imageCaptureException) {
        p.a();
        if (this.f57794g) {
            return;
        }
        n();
        q();
        r(imageCaptureException);
    }

    @Override // p287w.V
    public void d(n nVar) {
        p.a();
        if (this.f57794g) {
            nVar.close();
            return;
        }
        n();
        q();
        this.f57788a.t(nVar);
    }

    @Override // p287w.V
    public boolean e() {
        return this.f57794g;
    }

    @Override // p287w.V
    public void f(ImageCaptureException imageCaptureException) {
        p.a();
        if (this.f57794g) {
            return;
        }
        boolean zF = this.f57788a.f();
        if (!zF) {
            r(imageCaptureException);
        }
        q();
        this.f57792e.f(imageCaptureException);
        if (zF) {
            this.f57789b.a(this.f57788a);
        }
    }

    @Override // p287w.V
    public void g() {
        p.a();
        if (this.f57794g) {
            return;
        }
        if (!this.f57795h) {
            b();
        }
        this.f57792e.c(null);
    }

    @Override // p287w.V
    public void h(G.h hVar) {
        p.a();
        if (this.f57794g) {
            return;
        }
        n();
        q();
        this.f57788a.u(hVar);
    }

    void l(ImageCaptureException imageCaptureException) {
        p.a();
        if (this.f57791d.isDone()) {
            return;
        }
        k(imageCaptureException);
        r(imageCaptureException);
    }

    void m() {
        p.a();
        if (this.f57791d.isDone()) {
            return;
        }
        k(new ImageCaptureException(3, "The request is aborted silently and retried.", null));
        this.f57789b.a(this.f57788a);
    }

    f<Void> o() {
        p.a();
        return this.f57790c;
    }

    @Override // p287w.V
    public void onCaptureProcessProgressed(int i10) {
        p.a();
        if (this.f57794g) {
            return;
        }
        this.f57788a.q(i10);
    }

    f<Void> p() {
        p.a();
        return this.f57791d;
    }

    public void s(f<Void> fVar) {
        p.a();
        h.j(this.f57796i == null, "CaptureRequestFuture can only be set once.");
        this.f57796i = fVar;
    }
}
