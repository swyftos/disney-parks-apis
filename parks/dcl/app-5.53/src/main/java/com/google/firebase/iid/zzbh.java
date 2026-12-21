package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class zzbh implements ServiceConnection {
    private final Context zza;
    private final Intent zzb;
    private final ScheduledExecutorService zzc;
    private final Queue<zzbg> zzd;
    private zzbc zze;
    private boolean zzf;

    public zzbh(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, (ThreadFactory) new NamedThreadFactory("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private zzbh(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.zzd = new ArrayDeque();
        this.zzf = false;
        Context applicationContext = context.getApplicationContext();
        this.zza = applicationContext;
        this.zzb = new Intent(str).setPackage(applicationContext.getPackageName());
        this.zzc = scheduledExecutorService;
    }

    public final synchronized Task<Void> zza(Intent intent) {
        final zzbg zzbgVar;
        try {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                LogInstrumentation.d("FirebaseInstanceId", "new intent queued in the bind-strategy delivery");
            }
            zzbgVar = new zzbg(intent);
            ScheduledExecutorService scheduledExecutorService = this.zzc;
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable(zzbgVar) { // from class: com.google.firebase.iid.zzbj
                private final zzbg zza;

                {
                    this.zza = zzbgVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzc();
                }
            }, 9000L, TimeUnit.MILLISECONDS);
            zzbgVar.zza().addOnCompleteListener(scheduledExecutorService, new OnCompleteListener(scheduledFutureSchedule) { // from class: com.google.firebase.iid.zzbi
                private final ScheduledFuture zza;

                {
                    this.zza = scheduledFutureSchedule;
                }

                public final void onComplete(Task task) {
                    this.zza.cancel(false);
                }
            });
            this.zzd.add(zzbgVar);
            zza();
        } catch (Throwable th) {
            throw th;
        }
        return zzbgVar.zza();
    }

    private final synchronized void zza() {
        try {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                LogInstrumentation.d("FirebaseInstanceId", "flush queue called");
            }
            while (!this.zzd.isEmpty()) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    LogInstrumentation.d("FirebaseInstanceId", "found intent to be delivered");
                }
                zzbc zzbcVar = this.zze;
                if (zzbcVar != null && zzbcVar.isBinderAlive()) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        LogInstrumentation.d("FirebaseInstanceId", "binder is alive, sending the intent.");
                    }
                    this.zze.zza(this.zzd.poll());
                } else {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        boolean z = !this.zzf;
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("binder is dead. start connection? ");
                        sb.append(z);
                        LogInstrumentation.d("FirebaseInstanceId", sb.toString());
                    }
                    if (!this.zzf) {
                        this.zzf = true;
                        try {
                            if (ConnectionTracker.getInstance().bindService(this.zza, this.zzb, this, 65)) {
                                return;
                            } else {
                                LogInstrumentation.e("FirebaseInstanceId", "binding to the service failed");
                            }
                        } catch (SecurityException e) {
                            LogInstrumentation.e("FirebaseInstanceId", "Exception while binding the service", e);
                        }
                        this.zzf = false;
                        zzb();
                    }
                    return;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void zzb() {
        while (!this.zzd.isEmpty()) {
            this.zzd.poll().zzb();
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(componentName);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
                sb.append("onServiceConnected: ");
                sb.append(strValueOf);
                LogInstrumentation.d("FirebaseInstanceId", sb.toString());
            }
            this.zzf = false;
            if (!(iBinder instanceof zzbc)) {
                String strValueOf2 = String.valueOf(iBinder);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 28);
                sb2.append("Invalid service connection: ");
                sb2.append(strValueOf2);
                LogInstrumentation.e("FirebaseInstanceId", sb2.toString());
                zzb();
                return;
            }
            this.zze = (zzbc) iBinder;
            zza();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
            sb.append("onServiceDisconnected: ");
            sb.append(strValueOf);
            LogInstrumentation.d("FirebaseInstanceId", sb.toString());
        }
        zza();
    }
}
