package j4;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes.dex */
public abstract class n<T> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f16512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f16513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f16514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Class<?> f16515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f16516e = null;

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
        return this.f16514c;
    }

    public m c() {
        return this.f16516e;
    }

    public abstract T d();

    public boolean e() {
        return this.f16512a;
    }

    public void h(m mVar) {
        this.f16516e = mVar;
    }

    public abstract void i(T t5);

    void j(boolean z5) {
        this.f16513b = z5;
    }

    boolean k() {
        return this.f16513b;
    }

    static class a extends n<Float> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f16517f;

        a(float f6, float f7) {
            this.f16514c = f6;
            this.f16517f = f7;
            this.f16515d = Float.TYPE;
            this.f16512a = true;
        }

        @Override // j4.n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = this.f16512a ? new a(b(), this.f16517f) : new a(b());
            aVar.h(c());
            aVar.f16513b = this.f16513b;
            return aVar;
        }

        public float n() {
            return this.f16517f;
        }

        @Override // j4.n
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Float d() {
            return Float.valueOf(this.f16517f);
        }

        @Override // j4.n
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void i(Float f6) {
            if (f6 == null || f6.getClass() != Float.class) {
                return;
            }
            this.f16517f = f6.floatValue();
            this.f16512a = true;
        }

        a(float f6) {
            this.f16514c = f6;
            this.f16515d = Float.TYPE;
        }
    }
}
