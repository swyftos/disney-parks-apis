package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import p261u.H;

/* JADX INFO: compiled from: SettableImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f16987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H f16988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f16989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f16990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16991h;

    r(n nVar, H h10) {
        this(nVar, null, h10);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public H K0() {
        return this.f16988e;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public void Q(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, j(), g())) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f16987d) {
            this.f16989f = rect;
        }
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public int g() {
        return this.f16991h;
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n
    public int j() {
        return this.f16990g;
    }

    public r(n nVar, Size size, H h10) {
        super(nVar);
        this.f16987d = new Object();
        if (size == null) {
            this.f16990g = super.j();
            this.f16991h = super.g();
        } else {
            this.f16990g = size.getWidth();
            this.f16991h = size.getHeight();
        }
        this.f16988e = h10;
    }
}
