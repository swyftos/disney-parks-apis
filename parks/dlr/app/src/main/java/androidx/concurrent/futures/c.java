package androidx.concurrent.futures;

import com.google.common.util.concurrent.p;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class c {

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f6406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f<Void> f6407c = f.v();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6408d;

        a() {
        }

        private void e() {
            this.f6405a = null;
            this.f6406b = null;
            this.f6407c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            f<Void> fVar = this.f6407c;
            if (fVar != null) {
                fVar.addListener(runnable, executor);
            }
        }

        void b() {
            this.f6405a = null;
            this.f6406b = null;
            this.f6407c.r(null);
        }

        public boolean c(T t5) {
            this.f6408d = true;
            d<T> dVar = this.f6406b;
            boolean z5 = dVar != null && dVar.b(t5);
            if (z5) {
                e();
            }
            return z5;
        }

        public boolean d() {
            this.f6408d = true;
            d<T> dVar = this.f6406b;
            boolean z5 = dVar != null && dVar.a(true);
            if (z5) {
                e();
            }
            return z5;
        }

        public boolean f(Throwable th) {
            this.f6408d = true;
            d<T> dVar = this.f6406b;
            boolean z5 = dVar != null && dVar.c(th);
            if (z5) {
                e();
            }
            return z5;
        }

        protected void finalize() {
            f<Void> fVar;
            d<T> dVar = this.f6406b;
            if (dVar != null && !dVar.isDone()) {
                dVar.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f6405a));
            }
            if (this.f6408d || (fVar = this.f6407c) == null) {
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
    public interface InterfaceC0082c<T> {
        Object attachCompleter(a<T> aVar) throws Exception;
    }

    private static final class d<T> implements p<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a<T>> f6409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f6410b = new a();

        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String o() {
                a<T> aVar = d.this.f6409a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f6405a + "]";
            }
        }

        d(a<T> aVar) {
            this.f6409a = new WeakReference<>(aVar);
        }

        boolean a(boolean z5) {
            return this.f6410b.cancel(z5);
        }

        public void addListener(Runnable runnable, Executor executor) {
            this.f6410b.addListener(runnable, executor);
        }

        boolean b(T t5) {
            return this.f6410b.r(t5);
        }

        boolean c(Throwable th) {
            return this.f6410b.s(th);
        }

        public boolean cancel(boolean z5) {
            a<T> aVar = this.f6409a.get();
            boolean zCancel = this.f6410b.cancel(z5);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        public T get() throws ExecutionException, InterruptedException {
            return this.f6410b.get();
        }

        public boolean isCancelled() {
            return this.f6410b.isCancelled();
        }

        public boolean isDone() {
            return this.f6410b.isDone();
        }

        public String toString() {
            return this.f6410b.toString();
        }

        public T get(long j6, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f6410b.get(j6, timeUnit);
        }
    }

    public static <T> p<T> a(InterfaceC0082c<T> interfaceC0082c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f6406b = dVar;
        aVar.f6405a = interfaceC0082c.getClass();
        try {
            Object objAttachCompleter = interfaceC0082c.attachCompleter(aVar);
            if (objAttachCompleter == null) {
                return dVar;
            }
            aVar.f6405a = objAttachCompleter;
            return dVar;
        } catch (Exception e6) {
            dVar.c(e6);
            return dVar;
        }
    }
}
