package jo0;

import go0.k;
import go0.l;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes31.dex */
public final class a {
    static final xn0.e a = io0.a.g(new h());
    static final xn0.e b = io0.a.d(new b());
    static final xn0.e c = io0.a.e(new c());
    static final xn0.e d = l.d();
    static final xn0.e e = io0.a.f(new f());

    /* JADX INFO: renamed from: jo0.a$a, reason: collision with other inner class name */
    static final class C0028a {
        static final xn0.e a = new go0.b();
    }

    static final class b implements Callable<xn0.e> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public xn0.e call() throws Exception {
            return C0028a.a;
        }
    }

    static final class c implements Callable<xn0.e> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public xn0.e call() throws Exception {
            return d.a;
        }
    }

    static final class d {
        static final xn0.e a = new go0.c();
    }

    static final class e {
        static final xn0.e a = new go0.d();
    }

    static final class f implements Callable<xn0.e> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public xn0.e call() throws Exception {
            return e.a;
        }
    }

    static final class g {
        static final xn0.e a = new k();
    }

    static final class h implements Callable<xn0.e> {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public xn0.e call() throws Exception {
            return g.a;
        }
    }

    public static xn0.e a() {
        return io0.a.m(c);
    }
}
