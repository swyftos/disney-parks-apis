package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzq {
    private String zza;
    private boolean zzb;
    private com.google.android.gms.internal.measurement.zzcb.zzi zzc;
    private BitSet zzd;
    private BitSet zze;
    private Map<Integer, Long> zzf;
    private Map<Integer, List<Long>> zzg;
    private final /* synthetic */ zzo zzh;

    private zzq(zzo zzoVar, String str) {
        this.zzh = zzoVar;
        this.zza = str;
        this.zzb = true;
        this.zzd = new BitSet();
        this.zze = new BitSet();
        this.zzf = new ArrayMap();
        this.zzg = new ArrayMap();
    }

    private zzq(zzo zzoVar, String str, com.google.android.gms.internal.measurement.zzcb.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map, Map<Integer, Long> map2) {
        this.zzh = zzoVar;
        this.zza = str;
        this.zzd = bitSet;
        this.zze = bitSet2;
        this.zzf = map;
        this.zzg = new ArrayMap();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(map2.get(num));
                this.zzg.put(num, arrayList);
            }
        }
        this.zzb = false;
        this.zzc = zziVar;
    }

    final void zza(zzv zzvVar) {
        int iZza = zzvVar.zza();
        Boolean bool = zzvVar.zzc;
        if (bool != null) {
            this.zze.set(iZza, bool.booleanValue());
        }
        Boolean bool2 = zzvVar.zzd;
        if (bool2 != null) {
            this.zzd.set(iZza, bool2.booleanValue());
        }
        if (zzvVar.zze != null) {
            Long l = this.zzf.get(Integer.valueOf(iZza));
            long jLongValue = zzvVar.zze.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.zzf.put(Integer.valueOf(iZza), Long.valueOf(jLongValue));
            }
        }
        if (zzvVar.zzf != null) {
            List<Long> arrayList = this.zzg.get(Integer.valueOf(iZza));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.zzg.put(Integer.valueOf(iZza), arrayList);
            }
            if (zzvVar.zzb()) {
                arrayList.clear();
            }
            if (com.google.android.gms.internal.measurement.zzki.zzb() && this.zzh.zzt().zzd(this.zza, zzaq.zzbf) && zzvVar.zzc()) {
                arrayList.clear();
            }
            if (com.google.android.gms.internal.measurement.zzki.zzb() && this.zzh.zzt().zzd(this.zza, zzaq.zzbf)) {
                long jLongValue2 = zzvVar.zzf.longValue() / 1000;
                if (arrayList.contains(Long.valueOf(jLongValue2))) {
                    return;
                }
                arrayList.add(Long.valueOf(jLongValue2));
                return;
            }
            arrayList.add(Long.valueOf(zzvVar.zzf.longValue() / 1000));
        }
    }

    final com.google.android.gms.internal.measurement.zzcb.zza zza(int i) {
        ArrayList arrayList;
        List list;
        com.google.android.gms.internal.measurement.zzcb.zza.C0057zza c0057zzaZzh = com.google.android.gms.internal.measurement.zzcb.zza.zzh();
        c0057zzaZzh.zza(i);
        c0057zzaZzh.zza(this.zzb);
        com.google.android.gms.internal.measurement.zzcb.zzi zziVar = this.zzc;
        if (zziVar != null) {
            c0057zzaZzh.zza(zziVar);
        }
        com.google.android.gms.internal.measurement.zzcb.zzi.zza zzaVarZza = com.google.android.gms.internal.measurement.zzcb.zzi.zzi().zzb(zzkn.zza(this.zzd)).zza(zzkn.zza(this.zze));
        if (this.zzf == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.zzf.size());
            for (Integer num : this.zzf.keySet()) {
                arrayList.add((com.google.android.gms.internal.measurement.zzcb.zzb) ((com.google.android.gms.internal.measurement.zzfo) com.google.android.gms.internal.measurement.zzcb.zzb.zze().zza(num.intValue()).zza(this.zzf.get(num).longValue()).zzv()));
            }
        }
        zzaVarZza.zzc(arrayList);
        if (this.zzg == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList(this.zzg.size());
            for (Integer num2 : this.zzg.keySet()) {
                com.google.android.gms.internal.measurement.zzcb.zzj.zza zzaVarZza2 = com.google.android.gms.internal.measurement.zzcb.zzj.zze().zza(num2.intValue());
                List<Long> list2 = this.zzg.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    zzaVarZza2.zza(list2);
                }
                arrayList2.add((com.google.android.gms.internal.measurement.zzcb.zzj) ((com.google.android.gms.internal.measurement.zzfo) zzaVarZza2.zzv()));
            }
            list = arrayList2;
        }
        zzaVarZza.zzd(list);
        c0057zzaZzh.zza(zzaVarZza);
        return (com.google.android.gms.internal.measurement.zzcb.zza) ((com.google.android.gms.internal.measurement.zzfo) c0057zzaZzh.zzv());
    }

    /* synthetic */ zzq(zzo zzoVar, String str, com.google.android.gms.internal.measurement.zzcb.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, zzr zzrVar) {
        this(zzoVar, str, zziVar, bitSet, bitSet2, map, map2);
    }

    /* synthetic */ zzq(zzo zzoVar, String str, zzr zzrVar) {
        this(zzoVar, str);
    }
}
