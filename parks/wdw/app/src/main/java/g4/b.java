package g4;

import androidx.constraintlayout.motion.widget.n;
import c4.k;
import c4.m;

/* JADX INFO: loaded from: classes.dex */
public class b extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c4.n f11485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f11486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f11487c;

    public b() {
        c4.n nVar = new c4.n();
        this.f11485a = nVar;
        this.f11487c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.n
    public float a() {
        return this.f11487c.a();
    }

    public void b(float f6, float f7, float f8, float f9, float f10, float f11) {
        c4.n nVar = this.f11485a;
        this.f11487c = nVar;
        nVar.d(f6, f7, f8, f9, f10, f11);
    }

    public boolean c() {
        return this.f11487c.b();
    }

    public void d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i6) {
        if (this.f11486b == null) {
            this.f11486b = new k();
        }
        k kVar = this.f11486b;
        this.f11487c = kVar;
        kVar.d(f6, f7, f8, f9, f10, f11, f12, i6);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        return this.f11487c.getInterpolation(f6);
    }
}
