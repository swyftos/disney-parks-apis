package com.google.firebase.messaging;

import W4.C2005m;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.firebase.messaging.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayNotification.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C3241e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f32040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f32041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f32042c;

    public C3241e(Context context, N n10, ExecutorService executorService) {
        this.f32040a = executorService;
        this.f32041b = context;
        this.f32042c = n10;
    }

    private boolean b() {
        if (((KeyguardManager) this.f32041b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!A4.l.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f32041b.getSystemService("activity")).getRunningAppProcesses();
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

    private void c(C3239c.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f32041b.getSystemService("notification")).notify(aVar.f32028b, aVar.f32029c, aVar.f32027a.c());
    }

    private J d() {
        J jI = J.i(this.f32042c.p("gcm.n.image"));
        if (jI != null) {
            jI.D(this.f32040a);
        }
        return jI;
    }

    private void e(androidx.core.app.k.e eVar, J j10) {
        if (j10 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) C2005m.b(j10.k(), 5L, TimeUnit.SECONDS);
            eVar.r(bitmap);
            eVar.C(new androidx.core.app.k.b().b(bitmap).a(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            j10.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e10.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            j10.close();
        }
    }

    boolean a() {
        if (this.f32042c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        J jD = d();
        C3239c.a aVarE = C3239c.e(this.f32041b, this.f32042c);
        e(aVarE.f32027a, jD);
        c(aVarE);
        return true;
    }
}
