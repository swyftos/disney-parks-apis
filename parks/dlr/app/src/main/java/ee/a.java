package ee;

import android.annotation.SuppressLint;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes24.dex */
public abstract class a<K, A> {
    private final d<K> c;
    protected qe.c<A> e;
    final List<b> a = new ArrayList(1);
    private boolean b = false;
    protected float d = 0.0f;
    private A f = null;
    private float g = -1.0f;
    private float h = -1.0f;

    public interface b {
        void g();
    }

    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // ee.a.d
        public qe.a<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // ee.a.d
        public float b() {
            return 0.0f;
        }

        @Override // ee.a.d
        public boolean c(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // ee.a.d
        public boolean d(float f) {
            return false;
        }

        @Override // ee.a.d
        public float e() {
            return 1.0f;
        }

        @Override // ee.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    private interface d<T> {
        qe.a<T> a();

        float b();

        boolean c(float f);

        boolean d(float f);

        float e();

        boolean isEmpty();
    }

    private static final class e<T> implements d<T> {
        private final List<? extends qe.a<T>> a;
        private qe.a<T> c = null;
        private float d = -1.0f;
        private qe.a<T> b = f(0.0f);

        e(List<? extends qe.a<T>> list) {
            this.a = list;
        }

        private qe.a<T> f(float f) {
            List<? extends qe.a<T>> list = this.a;
            qe.a<T> aVar = list.get(list.size() - 1);
            if (f >= aVar.f()) {
                return aVar;
            }
            for (int size = this.a.size() - 2; size >= 1; size--) {
                qe.a<T> aVar2 = this.a.get(size);
                if (this.b != aVar2 && aVar2.a(f)) {
                    return aVar2;
                }
            }
            return this.a.get(0);
        }

        @Override // ee.a.d
        public qe.a<T> a() {
            return this.b;
        }

        @Override // ee.a.d
        public float b() {
            return this.a.get(0).f();
        }

        @Override // ee.a.d
        public boolean c(float f) {
            qe.a<T> aVar = this.c;
            qe.a<T> aVar2 = this.b;
            if (aVar == aVar2 && this.d == f) {
                return true;
            }
            this.c = aVar2;
            this.d = f;
            return false;
        }

        @Override // ee.a.d
        public boolean d(float f) {
            if (this.b.a(f)) {
                return !this.b.i();
            }
            this.b = f(f);
            return true;
        }

        @Override // ee.a.d
        public float e() {
            List<? extends qe.a<T>> list = this.a;
            return list.get(list.size() - 1).c();
        }

        @Override // ee.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    private static final class f<T> implements d<T> {
        private final qe.a<T> a;
        private float b = -1.0f;

        f(List<? extends qe.a<T>> list) {
            this.a = list.get(0);
        }

        @Override // ee.a.d
        public qe.a<T> a() {
            return this.a;
        }

        @Override // ee.a.d
        public float b() {
            return this.a.f();
        }

        @Override // ee.a.d
        public boolean c(float f) {
            if (this.b == f) {
                return true;
            }
            this.b = f;
            return false;
        }

        @Override // ee.a.d
        public boolean d(float f) {
            return !this.a.i();
        }

        @Override // ee.a.d
        public float e() {
            return this.a.c();
        }

        @Override // ee.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends qe.a<K>> list) {
        this.c = q(list);
    }

    @SuppressLint({"Range"})
    private float g() {
        if (this.g == -1.0f) {
            this.g = this.c.b();
        }
        return this.g;
    }

    private static <T> d<T> q(List<? extends qe.a<T>> list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.a.add(bVar);
    }

    protected qe.a<K> b() {
        if (be.f.h()) {
            be.f.b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        qe.a<K> aVarA = this.c.a();
        if (be.f.h()) {
            be.f.c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return aVarA;
    }

    @SuppressLint({"Range"})
    float c() {
        if (this.h == -1.0f) {
            this.h = this.c.e();
        }
        return this.h;
    }

    protected float d() {
        Interpolator interpolator;
        qe.a<K> aVarB = b();
        if (aVarB == null || aVarB.i() || (interpolator = aVarB.d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(e());
    }

    float e() {
        if (this.b) {
            return 0.0f;
        }
        qe.a<K> aVarB = b();
        if (aVarB.i()) {
            return 0.0f;
        }
        return (this.d - aVarB.f()) / (aVarB.c() - aVarB.f());
    }

    public float f() {
        return this.d;
    }

    public A h() {
        float fE = e();
        if (this.e == null && this.c.c(fE) && !p()) {
            return this.f;
        }
        qe.a<K> aVarB = b();
        Interpolator interpolator = aVarB.e;
        A aI = (interpolator == null || aVarB.f == null) ? i(aVarB, d()) : j(aVarB, fE, interpolator.getInterpolation(fE), aVarB.f.getInterpolation(fE));
        this.f = aI;
        return aI;
    }

    abstract A i(qe.a<K> aVar, float f2);

    protected A j(qe.a<K> aVar, float f2, float f3, float f4) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public boolean k() {
        return this.e != null;
    }

    public void l() {
        if (be.f.h()) {
            be.f.b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).g();
        }
        if (be.f.h()) {
            be.f.c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    public void m() {
        this.b = true;
    }

    public void n(float f2) {
        if (be.f.h()) {
            be.f.b("BaseKeyframeAnimation#setProgress");
        }
        if (this.c.isEmpty()) {
            if (be.f.h()) {
                be.f.c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f2 < g()) {
            f2 = g();
        } else if (f2 > c()) {
            f2 = c();
        }
        if (f2 == this.d) {
            if (be.f.h()) {
                be.f.c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.d = f2;
            if (this.c.d(f2)) {
                l();
            }
            if (be.f.h()) {
                be.f.c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    public void o(qe.c<A> cVar) {
        qe.c<A> cVar2 = this.e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    protected boolean p() {
        return false;
    }
}
