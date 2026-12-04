package com.google.firebase.messaging;

import X4.AbstractC0766j;
import X4.C0767k;
import X4.C0769m;
import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TopicsSubscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class g0 {
    private static final long i = TimeUnit.HOURS.toSeconds(8);
    private final Context a;
    private final M b;
    private final H c;
    private final FirebaseMessaging d;
    private final ScheduledExecutorService f;
    private final e0 h;
    private final Map<String, ArrayDeque<C0767k<Void>>> e = new S.a();
    private boolean g = false;

    private g0(FirebaseMessaging firebaseMessaging, M m, e0 e0Var, H h, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = firebaseMessaging;
        this.b = m;
        this.h = e0Var;
        this.c = h;
        this.a = context;
        this.f = scheduledExecutorService;
    }

    public static /* synthetic */ g0 a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, M m, H h) {
        return new g0(firebaseMessaging, m, e0.b(context, scheduledExecutorService), h, context, scheduledExecutorService);
    }

    private void b(d0 d0Var, C0767k<Void> c0767k) {
        ArrayDeque<C0767k<Void>> arrayDeque;
        synchronized (this.e) {
            try {
                String strE = d0Var.e();
                if (this.e.containsKey(strE)) {
                    arrayDeque = this.e.get(strE);
                } else {
                    ArrayDeque<C0767k<Void>> arrayDeque2 = new ArrayDeque<>();
                    this.e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(c0767k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static <T> void c(AbstractC0766j<T> abstractC0766j) throws IOException {
        try {
            C0769m.b(abstractC0766j, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e2);
            }
            throw ((RuntimeException) cause);
        }
    }

    private void d(String str) throws IOException {
        c(this.c.m(this.d.blockingGetToken(), str));
    }

    private void e(String str) throws IOException {
        c(this.c.n(this.d.blockingGetToken(), str));
    }

    static AbstractC0766j<g0> f(final FirebaseMessaging firebaseMessaging, final M m, final H h, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return C0769m.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.f0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g0.a(context, scheduledExecutorService, firebaseMessaging, m, h);
            }
        });
    }

    static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private void j(d0 d0Var) {
        synchronized (this.e) {
            try {
                String strE = d0Var.e();
                if (this.e.containsKey(strE)) {
                    ArrayDeque<C0767k<Void>> arrayDeque = this.e.get(strE);
                    C0767k<Void> c0767kPoll = arrayDeque.poll();
                    if (c0767kPoll != null) {
                        c0767kPoll.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.e.remove(strE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o() {
        if (i()) {
            return;
        }
        s(0L);
    }

    boolean g() {
        return this.h.c() != null;
    }

    synchronized boolean i() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    boolean k(d0 d0Var) throws IOException {
        byte b;
        try {
            String strB = d0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (strB.equals("S")) {
                b = 0;
            } else {
                b = -1;
            }
            if (b == 0) {
                d(d0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + d0Var.c() + " succeeded.");
                }
            } else if (b == 1) {
                e(d0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + d0Var.c() + " succeeded.");
                }
            } else if (h()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + d0Var + ".");
            }
            return true;
        } catch (IOException e) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void l(Runnable runnable, long j) {
        this.f.schedule(runnable, j, TimeUnit.SECONDS);
    }

    AbstractC0766j<Void> m(d0 d0Var) {
        this.h.a(d0Var);
        C0767k<Void> c0767k = new C0767k<>();
        b(d0Var, c0767k);
        return c0767k.a();
    }

    synchronized void n(boolean z) {
        this.g = z;
    }

    void p() {
        if (g()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0766j<Void> q(String str) {
        AbstractC0766j<Void> abstractC0766jM = m(d0.f(str));
        p();
        return abstractC0766jM;
    }

    boolean r() throws IOException {
        while (true) {
            synchronized (this) {
                try {
                    d0 d0VarC = this.h.c();
                    if (d0VarC == null) {
                        if (h()) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!k(d0VarC)) {
                        return false;
                    }
                    this.h.e(d0VarC);
                    j(d0VarC);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void s(long j) {
        l(new h0(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), i)), j);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC0766j<Void> t(String str) {
        AbstractC0766j<Void> abstractC0766jM = m(d0.g(str));
        p();
        return abstractC0766jM;
    }
}
