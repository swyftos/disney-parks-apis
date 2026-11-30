package fn0;

import bn0.j;
import java.util.concurrent.Callable;
import qm0.k;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a {
    static final k a = dn0.a.g(new h());
    static final k b = dn0.a.d(new b());
    static final k c = dn0.a.e(new c());
    static final k d = bn0.k.d();
    static final k e = dn0.a.f(new f());

    /* JADX INFO: renamed from: fn0.a$a, reason: collision with other inner class name */
    static final class C0023a {
        static final k a = new bn0.b();
    }

    static final class b implements Callable<k> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k call() throws Exception {
            return C0023a.a;
        }
    }

    static final class c implements Callable<k> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k call() throws Exception {
            return d.a;
        }
    }

    static final class d {
        static final k a = new bn0.c();
    }

    static final class e {
        static final k a = new bn0.d();
    }

    static final class f implements Callable<k> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k call() throws Exception {
            return e.a;
        }
    }

    static final class g {
        static final k a = new j();
    }

    static final class h implements Callable<k> {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k call() throws Exception {
            return g.a;
        }
    }

    public static k a() {
        return dn0.a.m(c);
    }
}
