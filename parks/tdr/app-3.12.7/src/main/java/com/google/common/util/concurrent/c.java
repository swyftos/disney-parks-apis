package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p254t5.i;
import p254t5.m;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c extends d {

    /* JADX INFO: compiled from: Futures.java */
    private static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f31731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<? super V> f31732b;

        a(Future<V> future, b<? super V> bVar) {
            this.f31731a = future;
            this.f31732b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.f31731a;
            if ((future instanceof p319y5.a) && (thA = p319y5.b.a((p319y5.a) future)) != null) {
                this.f31732b.a(thA);
                return;
            }
            try {
                this.f31732b.onSuccess(c.b(this.f31731a));
            } catch (ExecutionException e10) {
                this.f31732b.a(e10.getCause());
            } catch (Throwable th) {
                this.f31732b.a(th);
            }
        }

        public String toString() {
            return i.b(this).h(this.f31732b).toString();
        }
    }

    public static <V> void a(f<V> fVar, b<? super V> bVar, Executor executor) {
        m.j(bVar);
        fVar.i(new a(fVar, bVar), executor);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        m.q(future.isDone(), "Future was expected to be done: %s", future);
        return (V) h.a(future);
    }
}
