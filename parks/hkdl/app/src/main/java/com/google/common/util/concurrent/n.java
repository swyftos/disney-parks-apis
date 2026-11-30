package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class n {

    /* JADX INFO: Access modifiers changed from: private */
    static class a<V> extends g<V> implements p<V> {
        private static final ThreadFactory e;
        private static final Executor f;
        private final Executor a;
        private final e b;
        private final AtomicBoolean c;
        private final Future<V> d;

        static {
            ThreadFactory threadFactoryB = new w().e(true).f("ListenableFutureAdapter-thread-%d").b();
            e = threadFactoryB;
            f = Executors.newCachedThreadPool(threadFactoryB);
        }

        a(Future<V> future) {
            this(future, f);
        }

        public static /* synthetic */ void j(a aVar) {
            aVar.getClass();
            try {
                y.a(aVar.d);
            } catch (Throwable unused) {
            }
            aVar.b.b();
        }

        @Override // com.google.common.util.concurrent.p
        public void addListener(Runnable runnable, Executor executor) {
            this.b.a(runnable, executor);
            if (this.c.compareAndSet(false, true)) {
                if (this.d.isDone()) {
                    this.b.b();
                } else {
                    this.a.execute(new Runnable() { // from class: com.google.common.util.concurrent.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            n.a.j(this.a);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.b0
        public Future<V> i() {
            return this.d;
        }

        a(Future<V> future, Executor executor) {
            this.b = new e();
            this.c = new AtomicBoolean(false);
            this.d = (Future) com.google.common.base.p.s(future);
            this.a = (Executor) com.google.common.base.p.s(executor);
        }
    }

    public static <V> p<V> a(Future<V> future) {
        return future instanceof p ? (p) future : new a(future);
    }
}
