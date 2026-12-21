package A2;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p173n2.d f103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f115m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f116n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f118p;

    public a(p173n2.d dVar, T t10, T t11, Interpolator interpolator, float f10, Float f11) {
        this.f111i = -3987645.8f;
        this.f112j = -3987645.8f;
        this.f113k = 784923401;
        this.f114l = 784923401;
        this.f115m = Float.MIN_VALUE;
        this.f116n = Float.MIN_VALUE;
        this.f117o = null;
        this.f118p = null;
        this.f103a = dVar;
        this.f104b = t10;
        this.f105c = t11;
        this.f106d = interpolator;
        this.f107e = null;
        this.f108f = null;
        this.f109g = f10;
        this.f110h = f11;
    }

    public boolean a(float f10) {
        return f10 >= e() && f10 < b();
    }

    public float b() {
        if (this.f103a == null) {
            return 1.0f;
        }
        if (this.f116n == Float.MIN_VALUE) {
            if (this.f110h == null) {
                this.f116n = 1.0f;
            } else {
                this.f116n = e() + ((this.f110h.floatValue() - this.f109g) / this.f103a.e());
            }
        }
        return this.f116n;
    }

    public float c() {
        if (this.f112j == -3987645.8f) {
            this.f112j = ((Float) this.f105c).floatValue();
        }
        return this.f112j;
    }

    public int d() {
        if (this.f114l == 784923401) {
            this.f114l = ((Integer) this.f105c).intValue();
        }
        return this.f114l;
    }

    public float e() {
        p173n2.d dVar = this.f103a;
        if (dVar == null) {
            return 0.0f;
        }
        if (this.f115m == Float.MIN_VALUE) {
            this.f115m = (this.f109g - dVar.p()) / this.f103a.e();
        }
        return this.f115m;
    }

    public float f() {
        if (this.f111i == -3987645.8f) {
            this.f111i = ((Float) this.f104b).floatValue();
        }
        return this.f111i;
    }

    public int g() {
        if (this.f113k == 784923401) {
            this.f113k = ((Integer) this.f104b).intValue();
        }
        return this.f113k;
    }

    public boolean h() {
        return this.f106d == null && this.f107e == null && this.f108f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f104b + ", endValue=" + this.f105c + ", startFrame=" + this.f109g + ", endFrame=" + this.f110h + ", interpolator=" + this.f106d + '}';
    }

    public a(p173n2.d dVar, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.f111i = -3987645.8f;
        this.f112j = -3987645.8f;
        this.f113k = 784923401;
        this.f114l = 784923401;
        this.f115m = Float.MIN_VALUE;
        this.f116n = Float.MIN_VALUE;
        this.f117o = null;
        this.f118p = null;
        this.f103a = dVar;
        this.f104b = t10;
        this.f105c = t11;
        this.f106d = null;
        this.f107e = interpolator;
        this.f108f = interpolator2;
        this.f109g = f10;
        this.f110h = f11;
    }

    protected a(p173n2.d dVar, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f111i = -3987645.8f;
        this.f112j = -3987645.8f;
        this.f113k = 784923401;
        this.f114l = 784923401;
        this.f115m = Float.MIN_VALUE;
        this.f116n = Float.MIN_VALUE;
        this.f117o = null;
        this.f118p = null;
        this.f103a = dVar;
        this.f104b = t10;
        this.f105c = t11;
        this.f106d = interpolator;
        this.f107e = interpolator2;
        this.f108f = interpolator3;
        this.f109g = f10;
        this.f110h = f11;
    }

    public a(T t10) {
        this.f111i = -3987645.8f;
        this.f112j = -3987645.8f;
        this.f113k = 784923401;
        this.f114l = 784923401;
        this.f115m = Float.MIN_VALUE;
        this.f116n = Float.MIN_VALUE;
        this.f117o = null;
        this.f118p = null;
        this.f103a = null;
        this.f104b = t10;
        this.f105c = t10;
        this.f106d = null;
        this.f107e = null;
        this.f108f = null;
        this.f109g = Float.MIN_VALUE;
        this.f110h = Float.valueOf(Float.MAX_VALUE);
    }
}
