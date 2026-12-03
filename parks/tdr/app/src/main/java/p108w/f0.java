package p108w;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p098u.G;
import p112x.AbstractC1447h;
import p117y.p;

/* JADX INFO: compiled from: TakePictureRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20537a = new E.a().a();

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

    public static /* synthetic */ void e(f0 f0Var, int i5) {
        if (f0Var.l() != null) {
            f0Var.l().onCaptureProcessProgressed(i5);
        } else {
            f0Var.j();
        }
    }

    boolean f() {
        p.a();
        int i5 = this.f20537a;
        if (i5 <= 0) {
            return false;
        }
        this.f20537a = i5 - 1;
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

    abstract List<AbstractC1447h> p();

    void q(final int i5) {
        g().execute(new Runnable() { // from class: w.b0
            @Override // java.lang.Runnable
            public final void run() {
                f0.e(this.f20519a, i5);
            }
        });
    }

    void r(final ImageCaptureException imageCaptureException) {
        g().execute(new Runnable() { // from class: w.a0
            @Override // java.lang.Runnable
            public final void run() {
                f0.a(this.f20508a, imageCaptureException);
            }
        });
    }

    void s(final Bitmap bitmap) {
        g().execute(new Runnable() { // from class: w.d0
            @Override // java.lang.Runnable
            public final void run() {
                f0.d(this.f20527a, bitmap);
            }
        });
    }

    void t(final n nVar) {
        g().execute(new Runnable() { // from class: w.c0
            @Override // java.lang.Runnable
            public final void run() {
                f0.c(this.f20523a, nVar);
            }
        });
    }

    void u(final G.h hVar) {
        g().execute(new Runnable() { // from class: w.e0
            @Override // java.lang.Runnable
            public final void run() {
                f0.b(this.f20533a, hVar);
            }
        });
    }
}
