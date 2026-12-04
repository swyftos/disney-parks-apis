package androidx.concurrent.futures;

import com.google.common.util.concurrent.f;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CallbackToFutureAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<T> f7863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.d<Void> f7864c = androidx.concurrent.futures.d.z();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7865d;

        a() {
        }

        private void e() {
            this.f7862a = null;
            this.f7863b = null;
            this.f7864c = null;
        }

        public void a(Runnable runnable, Executor executor) {
            androidx.concurrent.futures.d<Void> dVar = this.f7864c;
            if (dVar != null) {
                dVar.b(runnable, executor);
            }
        }

        void b() {
            this.f7862a = null;
            this.f7863b = null;
            this.f7864c.v(null);
        }

        public boolean c(T t5) {
            this.f7865d = true;
            d<T> dVar = this.f7863b;
            boolean z4 = dVar != null && dVar.c(t5);
            if (z4) {
                e();
            }
            return z4;
        }

        public boolean d() {
            this.f7865d = true;
            d<T> dVar = this.f7863b;
            boolean z4 = dVar != null && dVar.a(true);
            if (z4) {
                e();
            }
            return z4;
        }

        public boolean f(Throwable th) {
            this.f7865d = true;
            d<T> dVar = this.f7863b;
            boolean z4 = dVar != null && dVar.d(th);
            if (z4) {
                e();
            }
            return z4;
        }

        protected void finalize() {
            androidx.concurrent.futures.d<Void> dVar;
            d<T> dVar2 = this.f7863b;
            if (dVar2 != null && !dVar2.isDone()) {
                dVar2.d(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f7862a));
            }
            if (this.f7865d || (dVar = this.f7864c) == null) {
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
    public interface InterfaceC0083c<T> {
        Object a(a<T> aVar) throws Exception;
    }

    /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
    private static final class d<T> implements f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final WeakReference<a<T>> f7866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.concurrent.futures.a<T> f7867b = new a();

        /* JADX INFO: compiled from: CallbackToFutureAdapter.java */
        class a extends androidx.concurrent.futures.a<T> {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String s() {
                a<T> aVar = d.this.f7866a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f7862a + "]";
            }
        }

        d(a<T> aVar) {
            this.f7866a = new WeakReference<>(aVar);
        }

        boolean a(boolean z4) {
            return this.f7867b.cancel(z4);
        }

        public void b(Runnable runnable, Executor executor) {
            this.f7867b.b(runnable, executor);
        }

        boolean c(T t5) {
            return this.f7867b.v(t5);
        }

        public boolean cancel(boolean z4) {
            a<T> aVar = this.f7866a.get();
            boolean zCancel = this.f7867b.cancel(z4);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        boolean d(Throwable th) {
            return this.f7867b.w(th);
        }

        public T get() throws ExecutionException, InterruptedException {
            return this.f7867b.get();
        }

        public boolean isCancelled() {
            return this.f7867b.isCancelled();
        }

        public boolean isDone() {
            return this.f7867b.isDone();
        }

        public String toString() {
            return this.f7867b.toString();
        }

        public T get(long j5, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f7867b.get(j5, timeUnit);
        }
    }

    public static <T> f<T> a(InterfaceC0083c<T> interfaceC0083c) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f7863b = dVar;
        aVar.f7862a = interfaceC0083c.getClass();
        try {
            Object objA = interfaceC0083c.a(aVar);
            if (objA != null) {
                aVar.f7862a = objA;
                return dVar;
            }
        } catch (Exception e5) {
            dVar.d(e5);
        }
        return dVar;
    }
}
