package B2;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p072o2.d f209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f224p;

    public a(p072o2.d dVar, T t5, T t6, Interpolator interpolator, float f5, Float f6) {
        this.f217i = -3987645.8f;
        this.f218j = -3987645.8f;
        this.f219k = 784923401;
        this.f220l = 784923401;
        this.f221m = Float.MIN_VALUE;
        this.f222n = Float.MIN_VALUE;
        this.f223o = null;
        this.f224p = null;
        this.f209a = dVar;
        this.f210b = t5;
        this.f211c = t6;
        this.f212d = interpolator;
        this.f213e = null;
        this.f214f = null;
        this.f215g = f5;
        this.f216h = f6;
    }

    public boolean a(float f5) {
        return f5 >= e() && f5 < b();
    }

    public float b() {
        if (this.f209a == null) {
            return 1.0f;
        }
        if (this.f222n == Float.MIN_VALUE) {
            if (this.f216h == null) {
                this.f222n = 1.0f;
            } else {
                this.f222n = e() + ((this.f216h.floatValue() - this.f215g) / this.f209a.e());
            }
        }
        return this.f222n;
    }

    public float c() {
        if (this.f218j == -3987645.8f) {
            this.f218j = ((Float) this.f211c).floatValue();
        }
        return this.f218j;
    }

    public int d() {
        if (this.f220l == 784923401) {
            this.f220l = ((Integer) this.f211c).intValue();
        }
        return this.f220l;
    }

    public float e() {
        p072o2.d dVar = this.f209a;
        if (dVar == null) {
            return 0.0f;
        }
        if (this.f221m == Float.MIN_VALUE) {
            this.f221m = (this.f215g - dVar.p()) / this.f209a.e();
        }
        return this.f221m;
    }

    public float f() {
        if (this.f217i == -3987645.8f) {
            this.f217i = ((Float) this.f210b).floatValue();
        }
        return this.f217i;
    }

    public int g() {
        if (this.f219k == 784923401) {
            this.f219k = ((Integer) this.f210b).intValue();
        }
        return this.f219k;
    }

    public boolean h() {
        return this.f212d == null && this.f213e == null && this.f214f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f210b + ", endValue=" + this.f211c + ", startFrame=" + this.f215g + ", endFrame=" + this.f216h + ", interpolator=" + this.f212d + '}';
    }

    public a(p072o2.d dVar, T t5, T t6, Interpolator interpolator, Interpolator interpolator2, float f5, Float f6) {
        this.f217i = -3987645.8f;
        this.f218j = -3987645.8f;
        this.f219k = 784923401;
        this.f220l = 784923401;
        this.f221m = Float.MIN_VALUE;
        this.f222n = Float.MIN_VALUE;
        this.f223o = null;
        this.f224p = null;
        this.f209a = dVar;
        this.f210b = t5;
        this.f211c = t6;
        this.f212d = null;
        this.f213e = interpolator;
        this.f214f = interpolator2;
        this.f215g = f5;
        this.f216h = f6;
    }

    protected a(p072o2.d dVar, T t5, T t6, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f5, Float f6) {
        this.f217i = -3987645.8f;
        this.f218j = -3987645.8f;
        this.f219k = 784923401;
        this.f220l = 784923401;
        this.f221m = Float.MIN_VALUE;
        this.f222n = Float.MIN_VALUE;
        this.f223o = null;
        this.f224p = null;
        this.f209a = dVar;
        this.f210b = t5;
        this.f211c = t6;
        this.f212d = interpolator;
        this.f213e = interpolator2;
        this.f214f = interpolator3;
        this.f215g = f5;
        this.f216h = f6;
    }

    public a(T t5) {
        this.f217i = -3987645.8f;
        this.f218j = -3987645.8f;
        this.f219k = 784923401;
        this.f220l = 784923401;
        this.f221m = Float.MIN_VALUE;
        this.f222n = Float.MIN_VALUE;
        this.f223o = null;
        this.f224p = null;
        this.f209a = null;
        this.f210b = t5;
        this.f211c = t5;
        this.f212d = null;
        this.f213e = null;
        this.f214f = null;
        this.f215g = Float.MIN_VALUE;
        this.f216h = Float.valueOf(Float.MAX_VALUE);
    }
}
