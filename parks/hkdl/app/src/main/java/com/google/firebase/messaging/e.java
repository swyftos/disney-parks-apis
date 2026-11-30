package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
class e {
    private final ExecutorService a;
    private final Context b;
    private final n0 c;

    public e(Context context, n0 n0Var, ExecutorService executorService) {
        this.a = executorService;
        this.b = context;
        this.c = n0Var;
    }

    private boolean b() {
        if (((KeyguardManager) this.b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!PlatformVersion.isAtLeastLollipop()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    if (runningAppProcessInfo.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void c(c.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            LogInstrumentation.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.b.getSystemService("notification")).notify(aVar.b, aVar.c, aVar.a.c());
    }

    private j0 d() {
        j0 j0VarI = j0.i(this.c.p("gcm.n.image"));
        if (j0VarI != null) {
            j0VarI.l(this.a);
        }
        return j0VarI;
    }

    private void e(androidx.core.app.o.e eVar, j0 j0Var) {
        if (j0Var == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) Tasks.await(j0Var.k(), 5L, TimeUnit.SECONDS);
            eVar.s(bitmap);
            eVar.E(new androidx.core.app.o.b().b(bitmap).a((Bitmap) null));
        } catch (InterruptedException unused) {
            LogInstrumentation.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            j0Var.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            LogInstrumentation.w("FirebaseMessaging", "Failed to download image: " + e.getCause());
        } catch (TimeoutException unused2) {
            LogInstrumentation.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            j0Var.close();
        }
    }

    boolean a() {
        if (this.c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        j0 j0VarD = d();
        c.a aVarE = c.e(this.b, this.c);
        e(aVarE.a, j0VarD);
        c(aVarE);
        return true;
    }
}
