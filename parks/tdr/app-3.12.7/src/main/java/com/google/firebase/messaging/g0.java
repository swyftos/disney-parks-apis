package com.google.firebase.messaging;

import W4.AbstractC2002j;
import W4.C2003k;
import W4.C2005m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class g0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f32057i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f32058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M f32059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f32060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f32061d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f32063f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e0 f32065h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, ArrayDeque<C2003k<Void>>> f32062e = new S.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32064g = false;

    private g0(FirebaseMessaging firebaseMessaging, M m10, e0 e0Var, H h10, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f32061d = firebaseMessaging;
        this.f32059b = m10;
        this.f32065h = e0Var;
        this.f32060c = h10;
        this.f32058a = context;
        this.f32063f = scheduledExecutorService;
    }

    public static /* synthetic */ g0 a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, M m10, H h10) {
        return new g0(firebaseMessaging, m10, e0.b(context, scheduledExecutorService), h10, context, scheduledExecutorService);
    }

    private void b(d0 d0Var, C2003k<Void> c2003k) {
        ArrayDeque<C2003k<Void>> arrayDeque;
        synchronized (this.f32062e) {
            try {
                String strE = d0Var.e();
                if (this.f32062e.containsKey(strE)) {
                    arrayDeque = this.f32062e.get(strE);
                } else {
                    ArrayDeque<C2003k<Void>> arrayDeque2 = new ArrayDeque<>();
                    this.f32062e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(c2003k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static <T> void c(AbstractC2002j<T> abstractC2002j) throws IOException {
        try {
            C2005m.b(abstractC2002j, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        }
    }

    private void d(String str) throws IOException {
        c(this.f32060c.m(this.f32061d.blockingGetToken(), str));
    }

    private void e(String str) throws IOException {
        c(this.f32060c.n(this.f32061d.blockingGetToken(), str));
    }

    static AbstractC2002j<g0> f(final FirebaseMessaging firebaseMessaging, final M m10, final H h10, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return C2005m.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.f0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g0.a(context, scheduledExecutorService, firebaseMessaging, m10, h10);
            }
        });
    }

    static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private void j(d0 d0Var) {
        synchronized (this.f32062e) {
            try {
                String strE = d0Var.e();
                if (this.f32062e.containsKey(strE)) {
                    ArrayDeque<C2003k<Void>> arrayDeque = this.f32062e.get(strE);
                    C2003k<Void> c2003kPoll = arrayDeque.poll();
                    if (c2003kPoll != null) {
                        c2003kPoll.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f32062e.remove(strE);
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
        return this.f32065h.c() != null;
    }

    synchronized boolean i() {
        return this.f32064g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    boolean k(d0 d0Var) throws IOException {
        byte b10;
        try {
            String strB = d0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (strB.equals("S")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                d(d0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + d0Var.c() + " succeeded.");
                }
            } else if (b10 == 1) {
                e(d0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + d0Var.c() + " succeeded.");
                }
            } else if (h()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + d0Var + ".");
            }
            return true;
        } catch (IOException e10) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e10.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e10.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void l(Runnable runnable, long j10) {
        this.f32063f.schedule(runnable, j10, TimeUnit.SECONDS);
    }

    AbstractC2002j<Void> m(d0 d0Var) {
        this.f32065h.a(d0Var);
        C2003k<Void> c2003k = new C2003k<>();
        b(d0Var, c2003k);
        return c2003k.a();
    }

    synchronized void n(boolean z10) {
        this.f32064g = z10;
    }

    void p() {
        if (g()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2002j<Void> q(String str) {
        AbstractC2002j<Void> abstractC2002jM = m(d0.f(str));
        p();
        return abstractC2002jM;
    }

    boolean r() throws IOException {
        while (true) {
            synchronized (this) {
                try {
                    d0 d0VarC = this.f32065h.c();
                    if (d0VarC == null) {
                        if (h()) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!k(d0VarC)) {
                        return false;
                    }
                    this.f32065h.e(d0VarC);
                    j(d0VarC);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void s(long j10) {
        l(new h0(this, this.f32058a, this.f32059b, Math.min(Math.max(30L, 2 * j10), f32057i)), j10);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC2002j<Void> t(String str) {
        AbstractC2002j<Void> abstractC2002jM = m(d0.g(str));
        p();
        return abstractC2002jM;
    }
}
