package f4;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class n<T> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f12469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f12470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f12471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Class<?> f12472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f12473e = null;

    public static n<Float> g(float f6) {
        return new a(f6);
    }

    public static n<Float> h(float f6, float f7) {
        return new a(f6, f7);
    }

    @Override // 
    @SuppressLint({"NoClone"})
    /* JADX INFO: renamed from: a */
    public abstract n<T> clone();

    public float b() {
        return this.f12471c;
    }

    public m c() {
        return this.f12473e;
    }

    public abstract T d();

    public boolean e() {
        return this.f12469a;
    }

    public void j(m mVar) {
        this.f12473e = mVar;
    }

    public abstract void k(T t6);

    void l(boolean z6) {
        this.f12470b = z6;
    }

    boolean m() {
        return this.f12470b;
    }

    static class a extends n<Float> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f12474f;

        a(float f6, float f7) {
            this.f12471c = f6;
            this.f12474f = f7;
            this.f12472d = Float.TYPE;
            this.f12469a = true;
        }

        @Override // f4.n
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a clone() {
            a aVar = this.f12469a ? new a(b(), this.f12474f) : new a(b());
            aVar.j(c());
            aVar.f12470b = this.f12470b;
            return aVar;
        }

        public float o() {
            return this.f12474f;
        }

        @Override // f4.n
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Float d() {
            return Float.valueOf(this.f12474f);
        }

        @Override // f4.n
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void k(Float f6) {
            if (f6 == null || f6.getClass() != Float.class) {
                return;
            }
            this.f12474f = f6.floatValue();
            this.f12469a = true;
        }

        a(float f6) {
            this.f12471c = f6;
            this.f12472d = Float.TYPE;
        }
    }
}
