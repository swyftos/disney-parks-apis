package I5;

import W4.AbstractC2002j;
import W4.C2003k;
import W4.InterfaceC1995c;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f2808a = t.c("awaitEvenIfOnMainThread task continuation executor");

    /* JADX INFO: compiled from: Utils.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f2809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2003k f2810b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: I5.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Utils.java */
        class C0044a<T> implements InterfaceC1995c<T, Void> {
            C0044a() {
            }

            @Override // W4.InterfaceC1995c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(AbstractC2002j<T> abstractC2002j) throws Exception {
                if (abstractC2002j.r()) {
                    a.this.f2810b.c(abstractC2002j.n());
                    return null;
                }
                a.this.f2810b.b(abstractC2002j.m());
                return null;
            }
        }

        a(Callable callable, C2003k c2003k) {
            this.f2809a = callable;
            this.f2810b = c2003k;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((AbstractC2002j) this.f2809a.call()).j(new C0044a());
            } catch (Exception e10) {
                this.f2810b.b(e10);
            }
        }
    }

    public static /* synthetic */ Void a(C2003k c2003k, AbstractC2002j abstractC2002j) {
        if (abstractC2002j.r()) {
            c2003k.e(abstractC2002j.n());
            return null;
        }
        Exception excM = abstractC2002j.m();
        Objects.requireNonNull(excM);
        c2003k.d(excM);
        return null;
    }

    public static /* synthetic */ Void b(C2003k c2003k, AbstractC2002j abstractC2002j) {
        if (abstractC2002j.r()) {
            c2003k.e(abstractC2002j.n());
            return null;
        }
        Exception excM = abstractC2002j.m();
        Objects.requireNonNull(excM);
        c2003k.d(excM);
        return null;
    }

    public static /* synthetic */ Object c(CountDownLatch countDownLatch, AbstractC2002j abstractC2002j) {
        countDownLatch.countDown();
        return null;
    }

    public static <T> T d(AbstractC2002j<T> abstractC2002j) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        abstractC2002j.k(f2808a, new InterfaceC1995c() { // from class: I5.F
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j2) {
                return I.c(countDownLatch, abstractC2002j2);
            }
        });
        countDownLatch.await(4L, TimeUnit.SECONDS);
        if (abstractC2002j.r()) {
            return abstractC2002j.n();
        }
        if (abstractC2002j.p()) {
            throw new CancellationException("Task is already canceled");
        }
        if (abstractC2002j.q()) {
            throw new IllegalStateException(abstractC2002j.m());
        }
        throw new TimeoutException();
    }

    public static <T> AbstractC2002j<T> e(Executor executor, Callable<AbstractC2002j<T>> callable) {
        C2003k c2003k = new C2003k();
        executor.execute(new a(callable, c2003k));
        return c2003k.a();
    }

    public static <T> AbstractC2002j<T> f(AbstractC2002j<T> abstractC2002j, AbstractC2002j<T> abstractC2002j2) {
        final C2003k c2003k = new C2003k();
        InterfaceC1995c<T, TContinuationResult> interfaceC1995c = new InterfaceC1995c() { // from class: I5.H
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j3) {
                return I.b(c2003k, abstractC2002j3);
            }
        };
        abstractC2002j.j(interfaceC1995c);
        abstractC2002j2.j(interfaceC1995c);
        return c2003k.a();
    }

    public static <T> AbstractC2002j<T> g(Executor executor, AbstractC2002j<T> abstractC2002j, AbstractC2002j<T> abstractC2002j2) {
        final C2003k c2003k = new C2003k();
        InterfaceC1995c<T, TContinuationResult> interfaceC1995c = new InterfaceC1995c() { // from class: I5.G
            @Override // W4.InterfaceC1995c
            public final Object a(AbstractC2002j abstractC2002j3) {
                return I.a(c2003k, abstractC2002j3);
            }
        };
        abstractC2002j.k(executor, interfaceC1995c);
        abstractC2002j2.k(executor, interfaceC1995c);
        return c2003k.a();
    }
}
