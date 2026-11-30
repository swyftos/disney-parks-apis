package th;

import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.List;
import x4.i;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    private static final g<Object> a = new C0312a();

    /* JADX INFO: renamed from: th.a$a, reason: collision with other inner class name */
    class C0312a implements g<Object> {
        C0312a() {
        }

        @Override // th.a.g
        public void a(Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // th.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // th.a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(List<T> list) {
            list.clear();
        }
    }

    public interface d<T> {
        T create();
    }

    @Instrumented
    private static final class e<T> implements x4.g<T> {
        private final d<T> a;
        private final g<T> b;
        private final x4.g<T> c;

        e(x4.g<T> gVar, d<T> dVar, g<T> gVar2) {
            this.c = gVar;
            this.a = dVar;
            this.b = gVar2;
        }

        public boolean a(T t) {
            if (t instanceof f) {
                ((f) t).e().b(true);
            }
            this.b.a(t);
            return this.c.a(t);
        }

        public T acquire() {
            T tCreate = (T) this.c.acquire();
            if (tCreate == null) {
                tCreate = this.a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    LogInstrumentation.v("FactoryPools", "Created new " + tCreate.getClass());
                }
            }
            if (tCreate instanceof f) {
                tCreate.e().b(false);
            }
            return (T) tCreate;
        }
    }

    public interface f {
        th.c e();
    }

    public interface g<T> {
        void a(T t);
    }

    private static <T extends f> x4.g<T> a(x4.g<T> gVar, d<T> dVar) {
        return b(gVar, dVar, c());
    }

    private static <T> x4.g<T> b(x4.g<T> gVar, d<T> dVar, g<T> gVar2) {
        return new e(gVar, dVar, gVar2);
    }

    private static <T> g<T> c() {
        return (g<T>) a;
    }

    public static <T extends f> x4.g<T> d(int i, d<T> dVar) {
        return a(new i(i), dVar);
    }

    public static <T> x4.g<List<T>> e() {
        return f(20);
    }

    public static <T> x4.g<List<T>> f(int i) {
        return b(new i(i), new b(), new c());
    }
}
