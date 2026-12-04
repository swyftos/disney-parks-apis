package com.google.firebase.remoteconfig.internal;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0760d;
import X4.InterfaceC0762f;
import X4.InterfaceC0763g;
import X4.InterfaceC0765i;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d {
    private static final Map<String, d> d = new HashMap();
    private static final Executor e = new androidx.profileinstaller.g();
    private final ExecutorService a;
    private final n b;
    private AbstractC0766j<e> c = null;

    /* JADX INFO: compiled from: ConfigCacheClient.java */
    private static class b<TResult> implements InterfaceC0763g<TResult>, InterfaceC0762f, InterfaceC0760d {
        private final CountDownLatch a;

        private b() {
            this.a = new CountDownLatch(1);
        }

        @Override // X4.InterfaceC0760d
        public void a() {
            this.a.countDown();
        }

        @Override // X4.InterfaceC0762f
        public void b(Exception exc) {
            this.a.countDown();
        }

        public boolean c(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.a.await(j, timeUnit);
        }

        @Override // X4.InterfaceC0763g
        public void onSuccess(TResult tresult) {
            this.a.countDown();
        }
    }

    private d(ExecutorService executorService, n nVar) {
        this.a = executorService;
        this.b = nVar;
    }

    public static /* synthetic */ AbstractC0766j a(d dVar, boolean z, e eVar, Void r3) {
        if (z) {
            dVar.k(eVar);
        } else {
            dVar.getClass();
        }
        return C0769m.f(eVar);
    }

    private static <TResult> TResult c(AbstractC0766j<TResult> abstractC0766j, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        b bVar = new b();
        Executor executor = e;
        abstractC0766j.i(executor, bVar);
        abstractC0766j.f(executor, bVar);
        abstractC0766j.a(executor, bVar);
        if (!bVar.c(j, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (abstractC0766j.r()) {
            return abstractC0766j.n();
        }
        throw new ExecutionException(abstractC0766j.m());
    }

    public static synchronized d h(ExecutorService executorService, n nVar) {
        String strB;
        Map<String, d> map;
        try {
            strB = nVar.b();
            map = d;
            if (!map.containsKey(strB)) {
                map.put(strB, new d(executorService, nVar));
            }
        } catch (Throwable th) {
            throw th;
        }
        return map.get(strB);
    }

    private synchronized void k(e eVar) {
        this.c = C0769m.f(eVar);
    }

    public void d() {
        synchronized (this) {
            this.c = C0769m.f(null);
        }
        this.b.a();
    }

    public synchronized AbstractC0766j<e> e() {
        try {
            AbstractC0766j<e> abstractC0766j = this.c;
            if (abstractC0766j == null || (abstractC0766j.q() && !this.c.r())) {
                ExecutorService executorService = this.a;
                final n nVar = this.b;
                Objects.requireNonNull(nVar);
                this.c = C0769m.c(executorService, new Callable() { // from class: com.google.firebase.remoteconfig.internal.a
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return nVar.d();
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public e f() {
        return g(5L);
    }

    e g(long j) {
        synchronized (this) {
            try {
                AbstractC0766j<e> abstractC0766j = this.c;
                if (abstractC0766j != null && abstractC0766j.r()) {
                    return this.c.n();
                }
                try {
                    return (e) c(e(), j, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractC0766j<e> i(e eVar) {
        return j(eVar, true);
    }

    public AbstractC0766j<e> j(final e eVar, final boolean z) {
        return C0769m.c(this.a, new Callable() { // from class: com.google.firebase.remoteconfig.internal.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b.e(eVar);
            }
        }).t(this.a, new InterfaceC0765i() { // from class: com.google.firebase.remoteconfig.internal.c
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                return d.a(this.a, z, eVar, (Void) obj);
            }
        });
    }
}
