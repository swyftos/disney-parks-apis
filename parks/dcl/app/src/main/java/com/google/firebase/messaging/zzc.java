package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@20.2.1 */
/* JADX INFO: loaded from: classes6.dex */
@Instrumented
final class zzc {
    private final Executor zza;
    private final Context zzb;
    private final zzt zzc;

    public zzc(Context context, zzt zztVar, Executor executor) {
        this.zza = executor;
        this.zzb = context;
        this.zzc = zztVar;
    }

    final boolean zza() {
        if (this.zzc.zzb("gcm.n.noui")) {
            return true;
        }
        if (!((KeyguardManager) this.zzb.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (!PlatformVersion.isAtLeastLollipop()) {
                SystemClock.sleep(10L);
            }
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.zzb.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        zzq zzqVarZza = zzq.zza(this.zzc.zza("gcm.n.image"));
        if (zzqVarZza != null) {
            zzqVarZza.zza(this.zza);
        }
        zza zzaVarZza = zzb.zza(this.zzb, this.zzc);
        NotificationCompat.Builder builder = zzaVarZza.zza;
        if (zzqVarZza != null) {
            try {
                Bitmap bitmap = (Bitmap) Tasks.await(zzqVarZza.zza(), 5L, TimeUnit.SECONDS);
                builder.setLargeIcon(bitmap);
                builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmap).bigLargeIcon(null));
            } catch (InterruptedException unused) {
                LogInstrumentation.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                zzqVarZza.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                String strValueOf = String.valueOf(e.getCause());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 26);
                sb.append("Failed to download image: ");
                sb.append(strValueOf);
                LogInstrumentation.w("FirebaseMessaging", sb.toString());
            } catch (TimeoutException unused2) {
                LogInstrumentation.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                zzqVarZza.close();
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            LogInstrumentation.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.zzb.getSystemService("notification")).notify(zzaVarZza.zzb, 0, zzaVarZza.zza.build());
        return true;
    }
}
