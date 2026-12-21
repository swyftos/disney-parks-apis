package com.google.firebase.iid;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f31889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FirebaseInstanceId f31890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    ExecutorService f31891d = b.b();

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    @VisibleForTesting
    static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v f31892a;

        public a(v vVar) {
            this.f31892a = vVar;
        }

        public void a() {
            if (FirebaseInstanceId.isDebugLogEnabled()) {
                Log.d("FirebaseInstanceId", "Connectivity change received registered");
            }
            this.f31892a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            v vVar = this.f31892a;
            if (vVar != null && vVar.c()) {
                if (FirebaseInstanceId.isDebugLogEnabled()) {
                    Log.d("FirebaseInstanceId", "Connectivity changed. Starting background sync.");
                }
                this.f31892a.f31890c.enqueueTaskWithDelaySeconds(this.f31892a, 0L);
                this.f31892a.b().unregisterReceiver(this);
                this.f31892a = null;
            }
        }
    }

    @VisibleForTesting
    v(FirebaseInstanceId firebaseInstanceId, long j10) {
        this.f31890c = firebaseInstanceId;
        this.f31888a = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f31889b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    Context b() {
        return this.f31890c.getApp().j();
    }

    boolean c() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @VisibleForTesting
    boolean d() throws IOException {
        if (!this.f31890c.tokenNeedsRefresh(this.f31890c.getTokenWithoutTriggeringSync())) {
            return true;
        }
        try {
            if (this.f31890c.blockingGetMasterToken() == null) {
                Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Token successfully retrieved");
            }
            return true;
        } catch (IOException e10) {
            if (!k.g(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.w("FirebaseInstanceId", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 52);
            sb2.append("Token retrieval failed: ");
            sb2.append(message);
            sb2.append(". Will retry token retrieval");
            Log.w("FirebaseInstanceId", sb2.toString());
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseInstanceId", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        if (t.a().c(b())) {
            this.f31889b.acquire();
        }
        try {
            this.f31890c.setSyncScheduledOrRunning(true);
            if (!this.f31890c.isGmsCorePresent()) {
                this.f31890c.setSyncScheduledOrRunning(false);
                if (!t.a().c(b())) {
                }
            } else if (!t.a().b(b()) || c()) {
                if (d()) {
                    this.f31890c.setSyncScheduledOrRunning(false);
                } else {
                    this.f31890c.syncWithDelaySecondsInternal(this.f31888a);
                }
                if (!t.a().c(b())) {
                }
            } else {
                new a(this).a();
                if (!t.a().c(b())) {
                }
            }
        } catch (IOException e10) {
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 93);
            sb2.append("Topic sync or token retrieval failed on hard failure exceptions: ");
            sb2.append(message);
            sb2.append(". Won't retry the operation.");
            Log.e("FirebaseInstanceId", sb2.toString());
            this.f31890c.setSyncScheduledOrRunning(false);
            if (!t.a().c(b())) {
            }
        } finally {
            if (t.a().c(b())) {
                this.f31889b.release();
            }
        }
    }
}
