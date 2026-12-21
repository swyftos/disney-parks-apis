package androidx.concurrent.futures;

import com.google.common.util.concurrent.f;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c {

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f17214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f17215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.d<Void> f17216c = androidx.concurrent.futures.d.B();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17217d;

        a() {
        }

        private void e() {
            this.f17214a = null;
            this.f17215b = null;
            this.f17216c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.concurrent.futures.d<Void> dVar = this.f17216c;
            if (dVar != null) {
                dVar.i(runnable, executor);
            }
        }

        void b() {
            this.f17214a = null;
            this.f17215b = null;
            this.f17216c.v(null);
        }

        public boolean c(T t10) {
            this.f17217d = true;
            d<T> dVar = this.f17215b;
            boolean z10 = dVar != null && dVar.b(t10);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean d() {
            this.f17217d = true;
            d<T> dVar = this.f17215b;
            boolean z10 = dVar != null && dVar.a(true);
            if (z10) {
                e();
            }
            return z10;
        }

        public boolean f(Throwable th) {
            this.f17217d = true;
            d<T> dVar = this.f17215b;
            boolean z10 = dVar != null && dVar.c(th);
            if (z10) {
                e();
            }
            return z10;
        }

        protected void finalize() {
            androidx.concurrent.futures.d<Void> dVar;
            d<T> dVar2 = this.f17215b;
            if (dVar2 != null && !dVar2.isDone()) {
                dVar2.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f17214a));
            }
            if (this.f17217d || (dVar = this.f17216c) == null) {
                return;
            }
            dVar.v(null);
        }
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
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
    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public interface InterfaceC0199c<T> {
        Object a(a<T> aVar) throws Exception;
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    private static final class d<T> implements f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a<T>> f17218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f17219b = new a();

        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String s() {
                a<T> aVar = d.this.f17218a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f17214a + "]";
            }
        }

        d(a<T> aVar) {
            this.f17218a = new WeakReference<>(aVar);
        }

        boolean a(boolean z10) {
            return this.f17219b.cancel(z10);
        }

        boolean b(T t10) {
            return this.f17219b.v(t10);
        }

        boolean c(Throwable th) {
            return this.f17219b.w(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a<T> aVar = this.f17218a.get();
            boolean zCancel = this.f17219b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.f17219b.get();
        }

        @Override // com.google.common.util.concurrent.f
        public void i(Runnable runnable, Executor executor) {
            this.f17219b.i(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f17219b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f17219b.isDone();
        }

        public String toString() {
            return this.f17219b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f17219b.get(j10, timeUnit);
        }
    }

    public static <T> f<T> a(InterfaceC0199c<T> interfaceC0199c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f17215b = dVar;
        aVar.f17214a = interfaceC0199c.getClass();
        try {
            Object objA = interfaceC0199c.a(aVar);
            if (objA != null) {
                aVar.f17214a = objA;
                return dVar;
            }
        } catch (Exception e10) {
            dVar.c(e10);
        }
        return dVar;
    }
}
