package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.measurement.zzng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzfs implements Runnable {
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzd zza;
    private final /* synthetic */ ServiceConnection zzb;
    private final /* synthetic */ zzft zzc;

    zzfs(zzft zzftVar, com.google.android.gms.internal.measurement.zzd zzdVar, ServiceConnection serviceConnection) {
        this.zzc = zzftVar;
        this.zza = zzdVar;
        this.zzb = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x010d  */
    @Override // java.lang.Runnable
    public final void run() {
        zzfq zzfqVar = this.zzc.zza;
        String str = this.zzc.zzb;
        com.google.android.gms.internal.measurement.zzd zzdVar = this.zza;
        ServiceConnection serviceConnection = this.zzb;
        Bundle bundleZza = zzfqVar.zza(str, zzdVar);
        zzfqVar.zza.zzq().zzd();
        if (bundleZza != null) {
            long j = bundleZza.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                zzfqVar.zza.zzr().zzi().zza("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleZza.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    zzfqVar.zza.zzr().zzf().zza("No referrer defined in Install Referrer response");
                } else {
                    zzfqVar.zza.zzr().zzx().zza("InstallReferrer API result", string);
                    zzkw zzkwVarZzi = zzfqVar.zza.zzi();
                    String strValueOf = String.valueOf(string);
                    Bundle bundleZza2 = zzkwVarZzi.zza(Uri.parse(strValueOf.length() != 0 ? "?".concat(strValueOf) : new String("?")));
                    if (bundleZza2 == null) {
                        zzfqVar.zza.zzr().zzf().zza("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleZza2.getString("medium");
                        if (string2 != null && !"(not set)".equalsIgnoreCase(string2) && !"organic".equalsIgnoreCase(string2)) {
                            long j2 = bundleZza.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j2 == 0) {
                                zzfqVar.zza.zzr().zzf().zza("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleZza2.putLong("click_timestamp", j2);
                                if (j == zzfqVar.zza.zzc().zzi.zza()) {
                                    zzfqVar.zza.zzu();
                                    zzfqVar.zza.zzr().zzx().zza("Install Referrer campaign has already been logged");
                                } else if (zzng.zzb()) {
                                    zzfqVar.zza.zzc().zzi.zza(j);
                                    zzfqVar.zza.zzu();
                                    zzfqVar.zza.zzr().zzx().zza("Logging Install Referrer campaign from sdk with ", "referrer API");
                                    bundleZza2.putString("_cis", "referrer API");
                                    zzfqVar.zza.zzh().zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_cmp", bundleZza2);
                                } else {
                                    zzfqVar.zza.zzc().zzi.zza(j);
                                    zzfqVar.zza.zzu();
                                    zzfqVar.zza.zzr().zzx().zza("Logging Install Referrer campaign from sdk with ", "referrer API");
                                    bundleZza2.putString("_cis", "referrer API");
                                    zzfqVar.zza.zzh().zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_cmp", bundleZza2);
                                }
                            }
                        } else if (j == zzfqVar.zza.zzc().zzi.zza()) {
                            zzfqVar.zza.zzu();
                            zzfqVar.zza.zzr().zzx().zza("Install Referrer campaign has already been logged");
                        } else if (zzng.zzb() || !zzfqVar.zza.zzb().zza(zzaq.zzca) || zzfqVar.zza.zzab()) {
                            zzfqVar.zza.zzc().zzi.zza(j);
                            zzfqVar.zza.zzu();
                            zzfqVar.zza.zzr().zzx().zza("Logging Install Referrer campaign from sdk with ", "referrer API");
                            bundleZza2.putString("_cis", "referrer API");
                            zzfqVar.zza.zzh().zza(TtmlNode.TEXT_EMPHASIS_AUTO, "_cmp", bundleZza2);
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            ConnectionTracker.getInstance().unbindService(zzfqVar.zza.zzn(), serviceConnection);
        }
    }
}
