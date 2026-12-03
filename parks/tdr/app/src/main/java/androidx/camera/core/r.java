package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import p098u.H;

/* JADX INFO: compiled from: SettableImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f7635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H f7636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f7637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f7638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7639h;

    r(n nVar, H h5) {
        this(nVar, null, h5);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public H J0() {
        return this.f7636e;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public void N(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, j(), g())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f7635d) {
            this.f7637f = rect;
        }
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public int g() {
        return this.f7639h;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public int j() {
        return this.f7638g;
    }

    public r(n nVar, Size size, H h5) {
        super(nVar);
        this.f7635d = new Object();
        if (size == null) {
            this.f7638g = super.j();
            this.f7639h = super.g();
        } else {
            this.f7638g = size.getWidth();
            this.f7639h = size.getHeight();
        }
        this.f7636e = h5;
    }
}
