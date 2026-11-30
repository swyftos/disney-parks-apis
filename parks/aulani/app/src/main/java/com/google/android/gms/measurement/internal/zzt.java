package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzt {
    private com.google.android.gms.internal.measurement.zzcc.zzc zza;
    private Long zzb;
    private long zzc;
    private final /* synthetic */ zzo zzd;

    private zzt(zzo zzoVar) {
        this.zzd = zzoVar;
    }

    final com.google.android.gms.internal.measurement.zzcc.zzc zza(String str, com.google.android.gms.internal.measurement.zzcc.zzc zzcVar) {
        String strZzc = zzcVar.zzc();
        List<com.google.android.gms.internal.measurement.zzcc.zze> listZza = zzcVar.zza();
        Long l = (Long) this.zzd.zzg().zzb(zzcVar, "_eid");
        boolean z = l != null;
        if (z && strZzc.equals("_ep")) {
            String str2 = (String) this.zzd.zzg().zzb(zzcVar, "_en");
            if (TextUtils.isEmpty(str2)) {
                this.zzd.zzr().zzg().zza("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.zza == null || this.zzb == null || l.longValue() != this.zzb.longValue()) {
                Pair<com.google.android.gms.internal.measurement.zzcc.zzc, Long> pairZza = this.zzd.zzi().zza(str, l);
                if (pairZza == null || pairZza.first == null) {
                    this.zzd.zzr().zzg().zza("Extra parameter without existing main event. eventName, eventId", str2, l);
                    return null;
                }
                this.zza = (com.google.android.gms.internal.measurement.zzcc.zzc) pairZza.first;
                this.zzc = ((Long) pairZza.second).longValue();
                this.zzb = (Long) this.zzd.zzg().zzb(this.zza, "_eid");
            }
            long j = this.zzc - 1;
            this.zzc = j;
            if (j <= 0) {
                zzad zzadVarZzi = this.zzd.zzi();
                zzadVarZzi.zzd();
                zzadVarZzi.zzr().zzx().zza("Clearing complex main event info. appId", str);
                try {
                    SQLiteDatabase sQLiteDatabaseC_ = zzadVarZzi.c_();
                    String[] strArr = {str};
                    if (sQLiteDatabaseC_ instanceof SQLiteDatabase) {
                        SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                        SQLiteInstrumentation.execSQL(sQLiteDatabaseC_, "delete from main_event_params where app_id=?", strArr);
                    } else {
                        sQLiteDatabaseC_.execSQL("delete from main_event_params where app_id=?", strArr);
                    }
                } catch (SQLiteException e) {
                    zzadVarZzi.zzr().zzf().zza("Error clearing complex main event", e);
                }
            } else {
                this.zzd.zzi().zza(str, l, this.zzc, this.zza);
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.zzcc.zze zzeVar : this.zza.zza()) {
                this.zzd.zzg();
                if (zzks.zza(zzcVar, zzeVar.zzb()) == null) {
                    arrayList.add(zzeVar);
                }
            }
            if (arrayList.isEmpty()) {
                this.zzd.zzr().zzg().zza("No unique parameters in main event. eventName", str2);
            } else {
                arrayList.addAll(listZza);
                listZza = arrayList;
            }
            strZzc = str2;
        } else if (z) {
            this.zzb = l;
            this.zza = zzcVar;
            Object objZzb = this.zzd.zzg().zzb(zzcVar, "_epc");
            long jLongValue = ((Long) (objZzb != null ? objZzb : 0L)).longValue();
            this.zzc = jLongValue;
            if (jLongValue <= 0) {
                this.zzd.zzr().zzg().zza("Complex event with zero extra param count. eventName", strZzc);
            } else {
                this.zzd.zzi().zza(str, l, this.zzc, zzcVar);
            }
        }
        return (com.google.android.gms.internal.measurement.zzcc.zzc) ((com.google.android.gms.internal.measurement.zzib) zzcVar.zzbl().zza(strZzc).zzc().zza(listZza).zzv());
    }

    /* synthetic */ zzt(zzo zzoVar, zzr zzrVar) {
        this(zzoVar);
    }
}
