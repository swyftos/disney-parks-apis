package p087r2;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<K> f19691c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected B2.c<A> f19693e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<b> f19689a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19690b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f19692d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private A f19694f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f19695g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f19696h = -1.0f;

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // r2.a.d
        public boolean a(float f5) {
            throw new IllegalStateException("not implemented");
        }

        @Override // r2.a.d
        public B2.a<T> b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // r2.a.d
        public boolean c(float f5) {
            return false;
        }

        @Override // r2.a.d
        public float d() {
            return 0.0f;
        }

        @Override // r2.a.d
        public float e() {
            return 1.0f;
        }

        @Override // r2.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private interface d<T> {
        boolean a(float f5);

        B2.a<T> b();

        boolean c(float f5);

        float d();

        float e();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends B2.a<T>> f19697a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private B2.a<T> f19699c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f19700d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private B2.a<T> f19698b = f(0.0f);

        e(List<? extends B2.a<T>> list) {
            this.f19697a = list;
        }

        private B2.a<T> f(float f5) {
            List<? extends B2.a<T>> list = this.f19697a;
            B2.a<T> aVar = list.get(list.size() - 1);
            if (f5 >= aVar.e()) {
                return aVar;
            }
            for (int size = this.f19697a.size() - 2; size >= 1; size--) {
                B2.a<T> aVar2 = this.f19697a.get(size);
                if (this.f19698b != aVar2 && aVar2.a(f5)) {
                    return aVar2;
                }
            }
            return this.f19697a.get(0);
        }

        @Override // r2.a.d
        public boolean a(float f5) {
            B2.a<T> aVar = this.f19699c;
            B2.a<T> aVar2 = this.f19698b;
            if (aVar == aVar2 && this.f19700d == f5) {
                return true;
            }
            this.f19699c = aVar2;
            this.f19700d = f5;
            return false;
        }

        @Override // r2.a.d
        public B2.a<T> b() {
            return this.f19698b;
        }

        @Override // r2.a.d
        public boolean c(float f5) {
            if (this.f19698b.a(f5)) {
                return !this.f19698b.h();
            }
            this.f19698b = f(f5);
            return true;
        }

        @Override // r2.a.d
        public float d() {
            return this.f19697a.get(0).e();
        }

        @Override // r2.a.d
        public float e() {
            List<? extends B2.a<T>> list = this.f19697a;
            return list.get(list.size() - 1).b();
        }

        @Override // r2.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final B2.a<T> f19701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f19702b = -1.0f;

        f(List<? extends B2.a<T>> list) {
            this.f19701a = list.get(0);
        }

        @Override // r2.a.d
        public boolean a(float f5) {
            if (this.f19702b == f5) {
                return true;
            }
            this.f19702b = f5;
            return false;
        }

        @Override // r2.a.d
        public B2.a<T> b() {
            return this.f19701a;
        }

        @Override // r2.a.d
        public boolean c(float f5) {
            return !this.f19701a.h();
        }

        @Override // r2.a.d
        public float d() {
            return this.f19701a.e();
        }

        @Override // r2.a.d
        public float e() {
            return this.f19701a.b();
        }

        @Override // r2.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends B2.a<K>> list) {
        this.f19691c = o(list);
    }

    private float g() {
        if (this.f19695g == -1.0f) {
            this.f19695g = this.f19691c.d();
        }
        return this.f19695g;
    }

    private static <T> d<T> o(List<? extends B2.a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f19689a.add(bVar);
    }

    protected B2.a<K> b() {
        p072o2.c.a("BaseKeyframeAnimation#getCurrentKeyframe");
        B2.a<K> aVarB = this.f19691c.b();
        p072o2.c.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return aVarB;
    }

    float c() {
        if (this.f19696h == -1.0f) {
            this.f19696h = this.f19691c.e();
        }
        return this.f19696h;
    }

    protected float d() {
        B2.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return aVarB.f212d.getInterpolation(e());
    }

    float e() {
        if (this.f19690b) {
            return 0.0f;
        }
        B2.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return (this.f19692d - aVarB.e()) / (aVarB.b() - aVarB.e());
    }

    public float f() {
        return this.f19692d;
    }

    public A h() {
        float fE = e();
        if (this.f19693e == null && this.f19691c.a(fE)) {
            return this.f19694f;
        }
        B2.a<K> aVarB = b();
        Interpolator interpolator = aVarB.f213e;
        A aI = (interpolator == null || aVarB.f214f == null) ? i(aVarB, d()) : j(aVarB, fE, interpolator.getInterpolation(fE), aVarB.f214f.getInterpolation(fE));
        this.f19694f = aI;
        return aI;
    }

    abstract A i(B2.a<K> aVar, float f5);

    protected A j(B2.a<K> aVar, float f5, float f6, float f7) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        for (int i5 = 0; i5 < this.f19689a.size(); i5++) {
            this.f19689a.get(i5).a();
        }
    }

    public void l() {
        this.f19690b = true;
    }

    public void m(float f5) {
        if (this.f19691c.isEmpty()) {
            return;
        }
        if (f5 < g()) {
            f5 = g();
        } else if (f5 > c()) {
            f5 = c();
        }
        if (f5 == this.f19692d) {
            return;
        }
        this.f19692d = f5;
        if (this.f19691c.c(f5)) {
            k();
        }
    }

    public void n(B2.c<A> cVar) {
        B2.c<A> cVar2 = this.f19693e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f19693e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
