package p238s2;

import android.graphics.PointF;

/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f51295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f51296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f51297c;

    public a() {
        this.f51295a = new PointF();
        this.f51296b = new PointF();
        this.f51297c = new PointF();
    }

    public PointF a() {
        return this.f51295a;
    }

    public PointF b() {
        return this.f51296b;
    }

    public PointF c() {
        return this.f51297c;
    }

    public void d(float f10, float f11) {
        this.f51295a.set(f10, f11);
    }

    public void e(float f10, float f11) {
        this.f51296b.set(f10, f11);
    }

    public void f(float f10, float f11) {
        this.f51297c.set(f10, f11);
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f51295a = pointF;
        this.f51296b = pointF2;
        this.f51297c = pointF3;
    }
}
