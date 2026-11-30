package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
class b1 implements Runnable {
    private final long a;
    private final PowerManager.WakeLock b;
    private final FirebaseMessaging c;

    @SuppressLint({"ThreadPoolCreation"})
    ExecutorService d = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) new LinkedBlockingQueue(), (ThreadFactory) new NamedThreadFactory("firebase-iid-executor"));

    @Instrumented
    static class a extends BroadcastReceiver {
        private b1 a;
        private Context b;

        public a(b1 b1Var) {
            this.a = b1Var;
        }

        public void a() {
            if (b1.c()) {
                LogInstrumentation.d("FirebaseMessaging", "Connectivity change received registered");
            }
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            b1 b1Var = this.a;
            if (b1Var != null) {
                Context contextB = b1Var.b();
                this.b = contextB;
                contextB.registerReceiver(this, intentFilter);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            b1 b1Var = this.a;
            if (b1Var != null && b1Var.d()) {
                if (b1.c()) {
                    LogInstrumentation.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.a.c.enqueueTaskWithDelaySeconds(this.a, 0L);
                Context context2 = this.b;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.a = null;
            }
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    public b1(FirebaseMessaging firebaseMessaging, long j) {
        this.c = firebaseMessaging;
        this.a = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    Context b() {
        return this.c.getApplicationContext();
    }

    boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    boolean e() throws IOException {
        try {
            if (this.c.blockingGetToken() == null) {
                LogInstrumentation.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            LogInstrumentation.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e) {
            if (!h0.i(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                LogInstrumentation.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            LogInstrumentation.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            LogInstrumentation.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (x0.b().e(b())) {
            this.b.acquire();
        }
        try {
            this.c.setSyncScheduledOrRunning(true);
            if (!this.c.isGmsCorePresent()) {
                this.c.setSyncScheduledOrRunning(false);
            } else if (!x0.b().d(b()) || d()) {
                if (e()) {
                    this.c.setSyncScheduledOrRunning(false);
                } else {
                    this.c.syncWithDelaySecondsInternal(this.a);
                }
            } else {
                new a(this).a();
            }
        } catch (IOException e) {
            LogInstrumentation.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");
            this.c.setSyncScheduledOrRunning(false);
        } finally {
            if (x0.b().e(b())) {
                this.b.release();
            }
        }
    }
}
