package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import com.disney.wdpro.commercecheckout.ui.utils.PriceUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes35.dex */
@Instrumented
class f1 {
    private static final long i = TimeUnit.HOURS.toSeconds(8);
    private final Context a;
    private final m0 b;
    private final h0 c;
    private final FirebaseMessaging d;
    private final ScheduledExecutorService f;
    private final d1 h;
    private final Map<String, ArrayDeque<TaskCompletionSource<Void>>> e = new androidx.collection.a();
    private boolean g = false;

    private f1(FirebaseMessaging firebaseMessaging, m0 m0Var, d1 d1Var, h0 h0Var, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = firebaseMessaging;
        this.b = m0Var;
        this.h = d1Var;
        this.c = h0Var;
        this.a = context;
        this.f = scheduledExecutorService;
    }

    public static /* synthetic */ f1 a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, m0 m0Var, h0 h0Var) {
        return new f1(firebaseMessaging, m0Var, d1.b(context, scheduledExecutorService), h0Var, context, scheduledExecutorService);
    }

    private void b(c1 c1Var, TaskCompletionSource<Void> taskCompletionSource) {
        ArrayDeque<TaskCompletionSource<Void>> arrayDeque;
        synchronized (this.e) {
            try {
                String strE = c1Var.e();
                if (this.e.containsKey(strE)) {
                    arrayDeque = this.e.get(strE);
                } else {
                    ArrayDeque<TaskCompletionSource<Void>> arrayDeque2 = new ArrayDeque<>();
                    this.e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static <T> void c(Task<T> task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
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

    static Task<f1> f(final FirebaseMessaging firebaseMessaging, final m0 m0Var, final h0 h0Var, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return Tasks.call(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.e1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f1.a(context, scheduledExecutorService, firebaseMessaging, m0Var, h0Var);
            }
        });
    }

    static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    private void j(c1 c1Var) {
        synchronized (this.e) {
            try {
                String strE = c1Var.e();
                if (this.e.containsKey(strE)) {
                    ArrayDeque<TaskCompletionSource<Void>> arrayDeque = this.e.get(strE);
                    TaskCompletionSource<Void> taskCompletionSourcePoll = arrayDeque.poll();
                    if (taskCompletionSourcePoll != null) {
                        taskCompletionSourcePoll.setResult((Object) null);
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

    boolean k(c1 c1Var) throws IOException {
        try {
            String strB = c1Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    e(c1Var.c());
                    if (!h()) {
                        return true;
                    }
                    LogInstrumentation.d("FirebaseMessaging", "Unsubscribe from topic: " + c1Var.c() + " succeeded.");
                    return true;
                }
            } else if (strB.equals("S")) {
                d(c1Var.c());
                if (!h()) {
                    return true;
                }
                LogInstrumentation.d("FirebaseMessaging", "Subscribe to topic: " + c1Var.c() + " succeeded.");
                return true;
            }
            if (!h()) {
                return true;
            }
            LogInstrumentation.d("FirebaseMessaging", "Unknown topic operation" + c1Var + PriceUtils.RADIX_POINT);
            return true;
        } catch (IOException e) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                LogInstrumentation.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            LogInstrumentation.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void l(Runnable runnable, long j) {
        this.f.schedule(runnable, j, TimeUnit.SECONDS);
    }

    Task<Void> m(c1 c1Var) {
        this.h.a(c1Var);
        TaskCompletionSource<Void> taskCompletionSource = new TaskCompletionSource<>();
        b(c1Var, taskCompletionSource);
        return taskCompletionSource.getTask();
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
    public Task<Void> q(String str) {
        Task<Void> taskM = m(c1.f(str));
        p();
        return taskM;
    }

    boolean r() throws IOException {
        while (true) {
            synchronized (this) {
                try {
                    c1 c1VarC = this.h.c();
                    if (c1VarC == null) {
                        if (h()) {
                            LogInstrumentation.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!k(c1VarC)) {
                        return false;
                    }
                    this.h.e(c1VarC);
                    j(c1VarC);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void s(long j) {
        l(new g1(this, this.a, this.b, Math.min(Math.max(30L, 2 * j), i)), j);
        n(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> t(String str) {
        Task<Void> taskM = m(c1.g(str));
        p();
        return taskM;
    }
}
