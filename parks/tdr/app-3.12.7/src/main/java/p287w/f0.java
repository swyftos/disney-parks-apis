package p287w;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p261u.G;
import p300x.AbstractC5660h;
import p313y.p;

/* JADX INFO: compiled from: TakePictureRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57852a = new E.a().a();

    /* JADX INFO: compiled from: TakePictureRequest.java */
    interface a {
        void a(f0 f0Var);
    }

    public static /* synthetic */ void a(f0 f0Var, ImageCaptureException imageCaptureException) {
        f0Var.j();
        if (!(f0Var.l() != null)) {
            throw new IllegalStateException("One and only one callback is allowed.");
        }
        G.f fVarL = f0Var.l();
        Objects.requireNonNull(fVarL);
        fVarL.c(imageCaptureException);
    }

    public static /* synthetic */ void b(f0 f0Var, G.h hVar) {
        G.f fVarL = f0Var.l();
        Objects.requireNonNull(fVarL);
        Objects.requireNonNull(hVar);
        fVarL.d(hVar);
    }

    public static /* synthetic */ void c(f0 f0Var, n nVar) {
        G.e eVarJ = f0Var.j();
        Objects.requireNonNull(eVarJ);
        Objects.requireNonNull(nVar);
        eVarJ.c(nVar);
    }

    public static /* synthetic */ void d(f0 f0Var, Bitmap bitmap) {
        if (f0Var.l() != null) {
            f0Var.l().a(bitmap);
        } else {
            f0Var.j();
        }
    }

    public static /* synthetic */ void e(f0 f0Var, int i10) {
        if (f0Var.l() != null) {
            f0Var.l().onCaptureProcessProgressed(i10);
        } else {
            f0Var.j();
        }
    }

    boolean f() {
        p.a();
        int i10 = this.f57852a;
        if (i10 <= 0) {
            return false;
        }
        this.f57852a = i10 - 1;
        return true;
    }

    abstract Executor g();

    abstract int h();

    abstract Rect i();

    public abstract G.e j();

    abstract int k();

    public abstract G.f l();

    abstract G.g m();

    abstract int n();

    abstract Matrix o();

    abstract List<AbstractC5660h> p();

    void q(final int i10) {
        g().execute(new Runnable() { // from class: w.b0
            @Override // java.lang.Runnable
            public final void run() {
                f0.e(this.f57834a, i10);
            }
        });
    }

    void r(final ImageCaptureException imageCaptureException) {
        g().execute(new Runnable() { // from class: w.a0
            @Override // java.lang.Runnable
            public final void run() {
                f0.a(this.f57823a, imageCaptureException);
            }
        });
    }

    void s(final Bitmap bitmap) {
        g().execute(new Runnable() { // from class: w.d0
            @Override // java.lang.Runnable
            public final void run() {
                f0.d(this.f57842a, bitmap);
            }
        });
    }

    void t(final n nVar) {
        g().execute(new Runnable() { // from class: w.c0
            @Override // java.lang.Runnable
            public final void run() {
                f0.c(this.f57838a, nVar);
            }
        });
    }

    void u(final G.h hVar) {
        g().execute(new Runnable() { // from class: w.e0
            @Override // java.lang.Runnable
            public final void run() {
                f0.b(this.f57848a, hVar);
            }
        });
    }
}
