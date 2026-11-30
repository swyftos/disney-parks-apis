package xm0;

import java.util.Comparator;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class a {
    static final vm0.d<Object, Object> a = new g();
    public static final Runnable b = new d();
    public static final vm0.a c = new C0177a();
    static final vm0.c<Object> d = new b();
    public static final vm0.c<Throwable> e = new e();
    public static final vm0.c<Throwable> f = new k();
    public static final vm0.e g = new c();
    static final vm0.f<Object> h = new l();
    static final vm0.f<Object> i = new f();
    static final Callable<Object> j = new j();
    static final Comparator<Object> k = new i();
    public static final vm0.c<cq0.a> l = new h();

    /* JADX INFO: renamed from: xm0.a$a, reason: collision with other inner class name */
    static final class C0177a implements vm0.a {
        C0177a() {
        }

        @Override // vm0.a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    static final class b implements vm0.c<Object> {
        b() {
        }

        @Override // vm0.c
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    static final class c implements vm0.e {
        c() {
        }
    }

    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    static final class e implements vm0.c<Throwable> {
        e() {
        }

        @Override // vm0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            dn0.a.l(th);
        }
    }

    static final class f implements vm0.f<Object> {
        f() {
        }
    }

    static final class g implements vm0.d<Object, Object> {
        g() {
        }

        @Override // vm0.d
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    static final class h implements vm0.c<cq0.a> {
        h() {
        }

        @Override // vm0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(cq0.a aVar) throws Exception {
            aVar.request(LongCompanionObject.MAX_VALUE);
        }
    }

    static final class i implements Comparator<Object> {
        i() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class j implements Callable<Object> {
        j() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    static final class k implements vm0.c<Throwable> {
        k() {
        }

        @Override // vm0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            dn0.a.l(new um0.c(th));
        }
    }

    static final class l implements vm0.f<Object> {
        l() {
        }
    }

    public static <T> vm0.c<T> a() {
        return (vm0.c<T>) d;
    }
}
