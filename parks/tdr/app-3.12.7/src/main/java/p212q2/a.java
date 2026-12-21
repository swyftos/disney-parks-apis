package p212q2;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<K> f50288c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected A2.c<A> f50290e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<b> f50286a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f50287b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f50289d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A f50291f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f50292g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f50293h = -1.0f;

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // q2.a.d
        public boolean a(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // q2.a.d
        public A2.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // q2.a.d
        public boolean c(float f10) {
            return false;
        }

        @Override // q2.a.d
        public float d() {
            return 0.0f;
        }

        @Override // q2.a.d
        public float e() {
            return 1.0f;
        }

        @Override // q2.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private interface d<T> {
        boolean a(float f10);

        A2.a<T> b();

        boolean c(float f10);

        float d();

        float e();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends A2.a<T>> f50294a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A2.a<T> f50296c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f50297d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private A2.a<T> f50295b = f(0.0f);

        e(List<? extends A2.a<T>> list) {
            this.f50294a = list;
        }

        private A2.a<T> f(float f10) {
            List<? extends A2.a<T>> list = this.f50294a;
            A2.a<T> aVar = list.get(list.size() - 1);
            if (f10 >= aVar.e()) {
                return aVar;
            }
            for (int size = this.f50294a.size() - 2; size >= 1; size--) {
                A2.a<T> aVar2 = this.f50294a.get(size);
                if (this.f50295b != aVar2 && aVar2.a(f10)) {
                    return aVar2;
                }
            }
            return this.f50294a.get(0);
        }

        @Override // q2.a.d
        public boolean a(float f10) {
            A2.a<T> aVar = this.f50296c;
            A2.a<T> aVar2 = this.f50295b;
            if (aVar == aVar2 && this.f50297d == f10) {
                return true;
            }
            this.f50296c = aVar2;
            this.f50297d = f10;
            return false;
        }

        @Override // q2.a.d
        public A2.a<T> b() {
            return this.f50295b;
        }

        @Override // q2.a.d
        public boolean c(float f10) {
            if (this.f50295b.a(f10)) {
                return !this.f50295b.h();
            }
            this.f50295b = f(f10);
            return true;
        }

        @Override // q2.a.d
        public float d() {
            return this.f50294a.get(0).e();
        }

        @Override // q2.a.d
        public float e() {
            List<? extends A2.a<T>> list = this.f50294a;
            return list.get(list.size() - 1).b();
        }

        @Override // q2.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A2.a<T> f50298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f50299b = -1.0f;

        f(List<? extends A2.a<T>> list) {
            this.f50298a = list.get(0);
        }

        @Override // q2.a.d
        public boolean a(float f10) {
            if (this.f50299b == f10) {
                return true;
            }
            this.f50299b = f10;
            return false;
        }

        @Override // q2.a.d
        public A2.a<T> b() {
            return this.f50298a;
        }

        @Override // q2.a.d
        public boolean c(float f10) {
            return !this.f50298a.h();
        }

        @Override // q2.a.d
        public float d() {
            return this.f50298a.e();
        }

        @Override // q2.a.d
        public float e() {
            return this.f50298a.b();
        }

        @Override // q2.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends A2.a<K>> list) {
        this.f50288c = o(list);
    }

    private float g() {
        if (this.f50292g == -1.0f) {
            this.f50292g = this.f50288c.d();
        }
        return this.f50292g;
    }

    private static <T> d<T> o(List<? extends A2.a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f50286a.add(bVar);
    }

    protected A2.a<K> b() {
        p173n2.c.a("BaseKeyframeAnimation#getCurrentKeyframe");
        A2.a<K> aVarB = this.f50288c.b();
        p173n2.c.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return aVarB;
    }

    float c() {
        if (this.f50293h == -1.0f) {
            this.f50293h = this.f50288c.e();
        }
        return this.f50293h;
    }

    protected float d() {
        A2.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return aVarB.f106d.getInterpolation(e());
    }

    float e() {
        if (this.f50287b) {
            return 0.0f;
        }
        A2.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return (this.f50289d - aVarB.e()) / (aVarB.b() - aVarB.e());
    }

    public float f() {
        return this.f50289d;
    }

    public A h() {
        float fE = e();
        if (this.f50290e == null && this.f50288c.a(fE)) {
            return this.f50291f;
        }
        A2.a<K> aVarB = b();
        Interpolator interpolator = aVarB.f107e;
        A aI = (interpolator == null || aVarB.f108f == null) ? i(aVarB, d()) : j(aVarB, fE, interpolator.getInterpolation(fE), aVarB.f108f.getInterpolation(fE));
        this.f50291f = aI;
        return aI;
    }

    abstract A i(A2.a<K> aVar, float f10);

    protected A j(A2.a<K> aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        for (int i10 = 0; i10 < this.f50286a.size(); i10++) {
            this.f50286a.get(i10).a();
        }
    }

    public void l() {
        this.f50287b = true;
    }

    public void m(float f10) {
        if (this.f50288c.isEmpty()) {
            return;
        }
        if (f10 < g()) {
            f10 = g();
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f50289d) {
            return;
        }
        this.f50289d = f10;
        if (this.f50288c.c(f10)) {
            k();
        }
    }

    public void n(A2.c<A> cVar) {
        A2.c<A> cVar2 = this.f50290e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f50290e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
