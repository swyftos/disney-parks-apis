package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzfz extends Thread {
    private final Object zza;
    private final BlockingQueue<zzfw<?>> zzb;
    private boolean zzc = false;
    private final /* synthetic */ zzfv zzd;

    public zzfz(zzfv zzfvVar, String str, BlockingQueue<zzfw<?>> blockingQueue) {
        this.zzd = zzfvVar;
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(blockingQueue);
        this.zza = new Object();
        this.zzb = blockingQueue;
        setName(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.zzd.zzh.acquire();
                z = true;
            } catch (InterruptedException e) {
                zza(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                zzfw<?> zzfwVarPoll = this.zzb.poll();
                if (zzfwVarPoll != null) {
                    Process.setThreadPriority(zzfwVarPoll.zza ? threadPriority : 10);
                    zzfwVarPoll.run();
                } else {
                    synchronized (this.zza) {
                        if (this.zzb.peek() == null && !this.zzd.zzi) {
                            try {
                                this.zza.wait(30000L);
                            } catch (InterruptedException e2) {
                                zza(e2);
                            }
                        }
                    }
                    synchronized (this.zzd.zzg) {
                        try {
                            if (this.zzb.peek() == null) {
                                break;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            if (this.zzd.zzt().zza(zzaq.zzbx)) {
                zzb();
            }
            zzb();
        } catch (Throwable th2) {
            zzb();
            throw th2;
        }
    }

    private final void zzb() {
        synchronized (this.zzd.zzg) {
            try {
                if (!this.zzc) {
                    this.zzd.zzh.release();
                    this.zzd.zzg.notifyAll();
                    if (this == this.zzd.zza) {
                        zzfv.zza(this.zzd, null);
                    } else if (this == this.zzd.zzb) {
                        zzfv.zzb(this.zzd, null);
                    } else {
                        this.zzd.zzr().zzf().zza("Current scheduler thread is neither worker nor network");
                    }
                    this.zzc = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza() {
        synchronized (this.zza) {
            this.zza.notifyAll();
        }
    }

    private final void zza(InterruptedException interruptedException) {
        this.zzd.zzr().zzi().zza(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }
}
