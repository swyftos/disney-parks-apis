package c4;

import androidx.constraintlayout.motion.widget.n;
import y3.k;
import y3.m;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y3.n f10564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f10565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f10566c;

    public b() {
        y3.n nVar = new y3.n();
        this.f10564a = nVar;
        this.f10566c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.n
    public float a() {
        return this.f10566c.a();
    }

    public void b(float f6, float f7, float f8, float f9, float f10, float f11) {
        y3.n nVar = this.f10564a;
        this.f10566c = nVar;
        nVar.d(f6, f7, f8, f9, f10, f11);
    }

    public boolean c() {
        return this.f10566c.b();
    }

    public void d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, int i6) {
        if (this.f10565b == null) {
            this.f10565b = new k();
        }
        k kVar = this.f10565b;
        this.f10566c = kVar;
        kVar.d(f6, f7, f8, f9, f10, f11, f12, i6);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        return this.f10566c.getInterpolation(f6);
    }
}
