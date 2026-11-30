package androidx.concurrent.futures;

import com.google.common.util.concurrent.p;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c {

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f6327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f<Void> f6328c = f.v();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6329d;

        a() {
        }

        private void e() {
            this.f6326a = null;
            this.f6327b = null;
            this.f6328c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            f<Void> fVar = this.f6328c;
            if (fVar != null) {
                fVar.addListener(runnable, executor);
            }
        }

        void b() {
            this.f6326a = null;
            this.f6327b = null;
            this.f6328c.r(null);
        }

        public boolean c(T t6) {
            this.f6329d = true;
            d<T> dVar = this.f6327b;
            boolean z6 = dVar != null && dVar.b(t6);
            if (z6) {
                e();
            }
            return z6;
        }

        public boolean d() {
            this.f6329d = true;
            d<T> dVar = this.f6327b;
            boolean z6 = dVar != null && dVar.a(true);
            if (z6) {
                e();
            }
            return z6;
        }

        public boolean f(Throwable th) {
            this.f6329d = true;
            d<T> dVar = this.f6327b;
            boolean z6 = dVar != null && dVar.c(th);
            if (z6) {
                e();
            }
            return z6;
        }

        protected void finalize() {
            f<Void> fVar;
            d<T> dVar = this.f6327b;
            if (dVar != null && !dVar.isDone()) {
                dVar.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f6326a));
            }
            if (this.f6329d || (fVar = this.f6328c) == null) {
                return;
            }
            fVar.r(null);
        }
    }

    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$c, reason: collision with other inner class name */
    public interface InterfaceC0086c<T> {
        Object attachCompleter(a<T> aVar) throws Exception;
    }

    private static final class d<T> implements p<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a<T>> f6330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f6331b = new a();

        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String o() {
                a<T> aVar = d.this.f6330a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f6326a + "]";
            }
        }

        d(a<T> aVar) {
            this.f6330a = new WeakReference<>(aVar);
        }

        boolean a(boolean z6) {
            return this.f6331b.cancel(z6);
        }

        public void addListener(Runnable runnable, Executor executor) {
            this.f6331b.addListener(runnable, executor);
        }

        boolean b(T t6) {
            return this.f6331b.r(t6);
        }

        boolean c(Throwable th) {
            return this.f6331b.s(th);
        }

        public boolean cancel(boolean z6) {
            a<T> aVar = this.f6330a.get();
            boolean zCancel = this.f6331b.cancel(z6);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        public T get() throws ExecutionException, InterruptedException {
            return this.f6331b.get();
        }

        public boolean isCancelled() {
            return this.f6331b.isCancelled();
        }

        public boolean isDone() {
            return this.f6331b.isDone();
        }

        public String toString() {
            return this.f6331b.toString();
        }

        public T get(long j6, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f6331b.get(j6, timeUnit);
        }
    }

    public static <T> p<T> a(InterfaceC0086c<T> interfaceC0086c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f6327b = dVar;
        aVar.f6326a = interfaceC0086c.getClass();
        try {
            Object objAttachCompleter = interfaceC0086c.attachCompleter(aVar);
            if (objAttachCompleter == null) {
                return dVar;
            }
            aVar.f6326a = objAttachCompleter;
            return dVar;
        } catch (Exception e7) {
            dVar.c(e7);
            return dVar;
        }
    }
}
