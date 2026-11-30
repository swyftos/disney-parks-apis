package co0;

import java.util.Comparator;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes31.dex */
public final class a {
    static final ao0.d<Object, Object> a = new g();
    public static final Runnable b = new d();
    public static final ao0.a c = new C0003a();
    static final ao0.c<Object> d = new b();
    public static final ao0.c<Throwable> e = new e();
    public static final ao0.c<Throwable> f = new k();
    public static final ao0.e g = new c();
    static final ao0.f<Object> h = new l();
    static final ao0.f<Object> i = new f();
    static final Callable<Object> j = new j();
    static final Comparator<Object> k = new i();
    public static final ao0.c<vr0.c> l = new h();

    /* JADX INFO: renamed from: co0.a$a, reason: collision with other inner class name */
    static final class C0003a implements ao0.a {
        C0003a() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    static final class b implements ao0.c<Object> {
        b() {
        }

        @Override // ao0.c
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    static final class c implements ao0.e {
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

    static final class e implements ao0.c<Throwable> {
        e() {
        }

        @Override // ao0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            io0.a.l(th);
        }
    }

    static final class f implements ao0.f<Object> {
        f() {
        }
    }

    static final class g implements ao0.d<Object, Object> {
        g() {
        }

        @Override // ao0.d
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    static final class h implements ao0.c<vr0.c> {
        h() {
        }

        @Override // ao0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(vr0.c cVar) throws Exception {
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

    static final class k implements ao0.c<Throwable> {
        k() {
        }

        @Override // ao0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            io0.a.l(new zn0.c(th));
        }
    }

    static final class l implements ao0.f<Object> {
        l() {
        }
    }
}
