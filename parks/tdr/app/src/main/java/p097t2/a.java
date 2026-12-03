package p097t2;

import android.graphics.PointF;

/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f19854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f19855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f19856c;

    public a() {
        this.f19854a = new PointF();
        this.f19855b = new PointF();
        this.f19856c = new PointF();
    }

    public PointF a() {
        return this.f19854a;
    }

    public PointF b() {
        return this.f19855b;
    }

    public PointF c() {
        return this.f19856c;
    }

    public void d(float f5, float f6) {
        this.f19854a.set(f5, f6);
    }

    public void e(float f5, float f6) {
        this.f19855b.set(f5, f6);
    }

    public void f(float f5, float f6) {
        this.f19856c.set(f5, f6);
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f19854a = pointF;
        this.f19855b = pointF2;
        this.f19856c = pointF3;
    }
}
