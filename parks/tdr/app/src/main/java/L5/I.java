package L5;

import X4.AbstractC0766j;
import X4.C0767k;
import X4.InterfaceC0759c;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I {
    private static final ExecutorService a = t.c("awaitEvenIfOnMainThread task continuation executor");

    /* JADX INFO: compiled from: Utils.java */
    class a implements Runnable {
        final /* synthetic */ Callable a;
        final /* synthetic */ C0767k b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: L5.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Utils.java */
        class C0008a<T> implements InterfaceC0759c<T, Void> {
            C0008a() {
            }

            @Override // X4.InterfaceC0759c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(AbstractC0766j<T> abstractC0766j) throws Exception {
                if (abstractC0766j.r()) {
                    a.this.b.c(abstractC0766j.n());
                    return null;
                }
                a.this.b.b(abstractC0766j.m());
                return null;
            }
        }

        a(Callable callable, C0767k c0767k) {
            this.a = callable;
            this.b = c0767k;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((AbstractC0766j) this.a.call()).j(new C0008a());
            } catch (Exception e) {
                this.b.b(e);
            }
        }
    }

    public static /* synthetic */ Void a(C0767k c0767k, AbstractC0766j abstractC0766j) {
        if (abstractC0766j.r()) {
            c0767k.e(abstractC0766j.n());
            return null;
        }
        Exception excM = abstractC0766j.m();
        Objects.requireNonNull(excM);
        c0767k.d(excM);
        return null;
    }

    public static /* synthetic */ Void b(C0767k c0767k, AbstractC0766j abstractC0766j) {
        if (abstractC0766j.r()) {
            c0767k.e(abstractC0766j.n());
            return null;
        }
        Exception excM = abstractC0766j.m();
        Objects.requireNonNull(excM);
        c0767k.d(excM);
        return null;
    }

    public static /* synthetic */ Object c(CountDownLatch countDownLatch, AbstractC0766j abstractC0766j) {
        countDownLatch.countDown();
        return null;
    }

    public static <T> T d(AbstractC0766j<T> abstractC0766j) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        abstractC0766j.k(a, new InterfaceC0759c() { // from class: L5.F
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j2) {
                return I.c(countDownLatch, abstractC0766j2);
            }
        });
        countDownLatch.await(4L, TimeUnit.SECONDS);
        if (abstractC0766j.r()) {
            return abstractC0766j.n();
        }
        if (abstractC0766j.p()) {
            throw new CancellationException("Task is already canceled");
        }
        if (abstractC0766j.q()) {
            throw new IllegalStateException(abstractC0766j.m());
        }
        throw new TimeoutException();
    }

    public static <T> AbstractC0766j<T> e(Executor executor, Callable<AbstractC0766j<T>> callable) {
        C0767k c0767k = new C0767k();
        executor.execute(new a(callable, c0767k));
        return c0767k.a();
    }

    public static <T> AbstractC0766j<T> f(AbstractC0766j<T> abstractC0766j, AbstractC0766j<T> abstractC0766j2) {
        final C0767k c0767k = new C0767k();
        InterfaceC0759c<T, TContinuationResult> interfaceC0759c = new InterfaceC0759c() { // from class: L5.H
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j3) {
                return I.b(c0767k, abstractC0766j3);
            }
        };
        abstractC0766j.j(interfaceC0759c);
        abstractC0766j2.j(interfaceC0759c);
        return c0767k.a();
    }

    public static <T> AbstractC0766j<T> g(Executor executor, AbstractC0766j<T> abstractC0766j, AbstractC0766j<T> abstractC0766j2) {
        final C0767k c0767k = new C0767k();
        InterfaceC0759c<T, TContinuationResult> interfaceC0759c = new InterfaceC0759c() { // from class: L5.G
            @Override // X4.InterfaceC0759c
            public final Object a(AbstractC0766j abstractC0766j3) {
                return I.a(c0767k, abstractC0766j3);
            }
        };
        abstractC0766j.k(executor, interfaceC0759c);
        abstractC0766j2.k(executor, interfaceC0759c);
        return c0767k.a();
    }
}
