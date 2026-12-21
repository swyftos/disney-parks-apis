package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import p261u.S;

/* JADX INFO: compiled from: PreviewViewMeteringPointFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class j extends S {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final PointF f17123e = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f17124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f17125c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f17126d;

    j(e eVar) {
        this.f17124b = eVar;
    }

    void b(Size size, int i10) {
        Rect rect;
        p313y.p.a();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.f17125c) != null) {
                    this.f17126d = this.f17124b.c(size, i10, rect);
                    return;
                }
                this.f17126d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(Rect rect) {
        a(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.f17125c = rect;
        }
    }
}
