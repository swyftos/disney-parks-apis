package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p059u5.i;
import p059u5.m;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class c extends d {

    /* JADX INFO: compiled from: Futures.java */
    private static final class a<V> implements Runnable {
        final Future<V> a;
        final b<? super V> b;

        a(Future<V> future, b<? super V> bVar) {
            this.a = future;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.a;
            if ((future instanceof p079z5.a) && (thA = p079z5.b.a((p079z5.a) future)) != null) {
                this.b.a(thA);
                return;
            }
            try {
                this.b.onSuccess(c.b(this.a));
            } catch (ExecutionException e) {
                this.b.a(e.getCause());
            } catch (Throwable th) {
                this.b.a(th);
            }
        }

        public String toString() {
            return i.b(this).h(this.b).toString();
        }
    }

    public static <V> void a(f<V> fVar, b<? super V> bVar, Executor executor) {
        m.j(bVar);
        fVar.b(new a(fVar, bVar), executor);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        m.q(future.isDone(), "Future was expected to be done: %s", future);
        return (V) h.a(future);
    }
}
