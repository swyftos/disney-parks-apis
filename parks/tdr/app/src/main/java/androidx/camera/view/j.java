package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import p098u.S;

/* JADX INFO: compiled from: PreviewViewMeteringPointFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class j extends S {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final PointF f7771e = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f7772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f7773c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f7774d;

    j(e eVar) {
        this.f7772b = eVar;
    }

    void b(Size size, int i5) {
        Rect rect;
        p117y.p.a();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f7773c) != null) {
                    this.f7774d = this.f7772b.c(size, i5, rect);
                    return;
                }
                this.f7774d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(Rect rect) {
        a(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f7773c = rect;
        }
    }
}
