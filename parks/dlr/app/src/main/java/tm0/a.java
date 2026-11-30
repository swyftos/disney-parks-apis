package tm0;

import java.util.concurrent.Callable;
import qm0.k;
import qm0.l;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a {
    static final hm0.e a = sm0.a.g(new h());
    static final hm0.e b = sm0.a.d(new b());
    static final hm0.e c = sm0.a.e(new c());
    static final hm0.e d = l.d();
    static final hm0.e e = sm0.a.f(new f());

    /* JADX INFO: renamed from: tm0.a$a, reason: collision with other inner class name */
    static final class C0054a {
        static final hm0.e a = new qm0.b();
    }

    static final class b implements Callable<hm0.e> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public hm0.e call() throws Exception {
            return C0054a.a;
        }
    }

    static final class c implements Callable<hm0.e> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public hm0.e call() throws Exception {
            return d.a;
        }
    }

    static final class d {
        static final hm0.e a = new qm0.c();
    }

    static final class e {
        static final hm0.e a = new qm0.d();
    }

    static final class f implements Callable<hm0.e> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public hm0.e call() throws Exception {
            return e.a;
        }
    }

    static final class g {
        static final hm0.e a = new k();
    }

    static final class h implements Callable<hm0.e> {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public hm0.e call() throws Exception {
            return g.a;
        }
    }

    public static hm0.e a() {
        return sm0.a.m(c);
    }
}
