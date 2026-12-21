package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.ConnectionTracker;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzfr implements Runnable {
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzd zza;
    private final /* synthetic */ ServiceConnection zzb;
    private final /* synthetic */ zzfo zzc;

    zzfr(zzfo zzfoVar, com.google.android.gms.internal.measurement.zzd zzdVar, ServiceConnection serviceConnection) {
        this.zzc = zzfoVar;
        this.zza = zzdVar;
        this.zzb = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:38:0x0107  */
    @Override // java.lang.Runnable
    public final void run() {
        zzfo zzfoVar = this.zzc;
        zzfp zzfpVar = zzfoVar.zza;
        String str = zzfoVar.zzb;
        com.google.android.gms.internal.measurement.zzd zzdVar = this.zza;
        ServiceConnection serviceConnection = this.zzb;
        Bundle bundleZza = zzfpVar.zza(str, zzdVar);
        zzfpVar.zza.zzq().zzd();
        if (bundleZza != null) {
            long j = bundleZza.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                zzfpVar.zza.zzr().zzi().zza("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleZza.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    zzfpVar.zza.zzr().zzf().zza("No referrer defined in Install Referrer response");
                } else {
                    zzfpVar.zza.zzr().zzx().zza("InstallReferrer API result", string);
                    Bundle bundleZza2 = zzfpVar.zza.zzi().zza(Uri.parse(string.length() != 0 ? "?".concat(string) : new String("?")));
                    if (bundleZza2 == null) {
                        zzfpVar.zza.zzr().zzf().zza("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleZza2.getString("medium");
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j2 = bundleZza.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                zzfpVar.zza.zzr().zzf().zza("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleZza2.putLong("click_timestamp", j2);
                                if (j == zzfpVar.zza.zzc().zzi.zza()) {
                                    zzfpVar.zza.zzu();
                                    zzfpVar.zza.zzr().zzx().zza("Install Referrer campaign has already been logged");
                                } else if (com.google.android.gms.internal.measurement.zzko.zzb()) {
                                    zzfpVar.zza.zzc().zzi.zza(j);
                                    zzfpVar.zza.zzu();
                                    zzfpVar.zza.zzr().zzx().zza("Logging Install Referrer campaign from sdk with ", "referrer API");
                                    bundleZza2.putString("_cis", "referrer API");
                                    zzfpVar.zza.zzh().zza("auto", "_cmp", bundleZza2);
                                } else {
                                    zzfpVar.zza.zzc().zzi.zza(j);
                                    zzfpVar.zza.zzu();
                                    zzfpVar.zza.zzr().zzx().zza("Logging Install Referrer campaign from sdk with ", "referrer API");
                                    bundleZza2.putString("_cis", "referrer API");
                                    zzfpVar.zza.zzh().zza("auto", "_cmp", bundleZza2);
                                }
                            }
                        } else if (j == zzfpVar.zza.zzc().zzi.zza()) {
                            zzfpVar.zza.zzu();
                            zzfpVar.zza.zzr().zzx().zza("Install Referrer campaign has already been logged");
                        } else if (com.google.android.gms.internal.measurement.zzko.zzb() || !zzfpVar.zza.zzb().zza(zzaq.zzca) || zzfpVar.zza.zzab()) {
                            zzfpVar.zza.zzc().zzi.zza(j);
                            zzfpVar.zza.zzu();
                            zzfpVar.zza.zzr().zzx().zza("Logging Install Referrer campaign from sdk with ", "referrer API");
                            bundleZza2.putString("_cis", "referrer API");
                            zzfpVar.zza.zzh().zza("auto", "_cmp", bundleZza2);
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            ConnectionTracker.getInstance().unbindService(zzfpVar.zza.zzn(), serviceConnection);
        }
    }
}
