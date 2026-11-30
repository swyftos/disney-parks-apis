package j4;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class n<T> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f17157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f17158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f17159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Class<?> f17160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f17161e = null;

    public static n<Float> f(float f6) {
        return new a(f6);
    }

    public static n<Float> g(float f6, float f7) {
        return new a(f6, f7);
    }

    @Override // 
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: a */
    public abstract n<T> clone();

    public float b() {
        return this.f17159c;
    }

    public m c() {
        return this.f17161e;
    }

    public abstract T d();

    public boolean e() {
        return this.f17157a;
    }

    public void h(m mVar) {
        this.f17161e = mVar;
    }

    public abstract void i(T t5);

    void j(boolean z5) {
        this.f17158b = z5;
    }

    boolean k() {
        return this.f17158b;
    }

    static class a extends n<Float> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f17162f;

        a(float f6, float f7) {
            this.f17159c = f6;
            this.f17162f = f7;
            this.f17160d = Float.TYPE;
            this.f17157a = true;
        }

        @Override // j4.n
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = this.f17157a ? new a(b(), this.f17162f) : new a(b());
            aVar.h(c());
            aVar.f17158b = this.f17158b;
            return aVar;
        }

        public float n() {
            return this.f17162f;
        }

        @Override // j4.n
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Float d() {
            return Float.valueOf(this.f17162f);
        }

        @Override // j4.n
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void i(Float f6) {
            if (f6 == null || f6.getClass() != Float.class) {
                return;
            }
            this.f17162f = f6.floatValue();
            this.f17157a = true;
        }

        a(float f6) {
            this.f17159c = f6;
            this.f17160d = Float.TYPE;
        }
    }
}
