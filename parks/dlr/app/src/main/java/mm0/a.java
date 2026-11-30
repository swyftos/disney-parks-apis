package mm0;

import java.util.Comparator;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a {
    static final km0.d<Object, Object> a = new g();
    public static final Runnable b = new d();
    public static final km0.a c = new C0038a();
    static final km0.c<Object> d = new b();
    public static final km0.c<Throwable> e = new e();
    public static final km0.c<Throwable> f = new k();
    public static final km0.e g = new c();
    static final km0.f<Object> h = new l();
    static final km0.f<Object> i = new f();
    static final Callable<Object> j = new j();
    static final Comparator<Object> k = new i();
    public static final km0.c<fq0.c> l = new h();

    /* JADX INFO: renamed from: mm0.a$a, reason: collision with other inner class name */
    static final class C0038a implements km0.a {
        C0038a() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    static final class b implements km0.c<Object> {
        b() {
        }

        @Override // km0.c
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    static final class c implements km0.e {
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

    static final class e implements km0.c<Throwable> {
        e() {
        }

        @Override // km0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            sm0.a.l(th);
        }
    }

    static final class f implements km0.f<Object> {
        f() {
        }
    }

    static final class g implements km0.d<Object, Object> {
        g() {
        }

        @Override // km0.d
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    static final class h implements km0.c<fq0.c> {
        h() {
        }

        @Override // km0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(fq0.c cVar) throws Exception {
            cVar.request(LongCompanionObject.MAX_VALUE);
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

    static final class k implements km0.c<Throwable> {
        k() {
        }

        @Override // km0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            sm0.a.l(new jm0.c(th));
        }
    }

    static final class l implements km0.f<Object> {
        l() {
        }
    }
}
