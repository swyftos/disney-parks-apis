package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzna;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzq {
    private String zza;
    private boolean zzb;
    private com.google.android.gms.internal.measurement.zzcc.zzi zzc;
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

    private zzq(zzo zzoVar, String str, com.google.android.gms.internal.measurement.zzcc.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map, Map<Integer, Long> map2) {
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
        if (zzvVar.zzc != null) {
            this.zze.set(iZza, zzvVar.zzc.booleanValue());
        }
        if (zzvVar.zzd != null) {
            this.zzd.set(iZza, zzvVar.zzd.booleanValue());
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
            if (zzna.zzb() && this.zzh.zzt().zzd(this.zza, zzaq.zzbf) && zzvVar.zzc()) {
                arrayList.clear();
            }
            if (zzna.zzb() && this.zzh.zzt().zzd(this.zza, zzaq.zzbf)) {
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

    final com.google.android.gms.internal.measurement.zzcc.zza zza(int i) {
        ArrayList arrayList;
        List listEmptyList;
        com.google.android.gms.internal.measurement.zzcc.zza.C0011zza c0011zzaZzh = com.google.android.gms.internal.measurement.zzcc.zza.zzh();
        c0011zzaZzh.zza(i);
        c0011zzaZzh.zza(this.zzb);
        com.google.android.gms.internal.measurement.zzcc.zzi zziVar = this.zzc;
        if (zziVar != null) {
            c0011zzaZzh.zza(zziVar);
        }
        com.google.android.gms.internal.measurement.zzcc.zzi.zza zzaVarZza = com.google.android.gms.internal.measurement.zzcc.zzi.zzi().zzb(zzks.zza(this.zzd)).zza(zzks.zza(this.zze));
        if (this.zzf == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.zzf.size());
            Iterator<Integer> it = this.zzf.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                arrayList.add((com.google.android.gms.internal.measurement.zzcc.zzb) ((com.google.android.gms.internal.measurement.zzib) com.google.android.gms.internal.measurement.zzcc.zzb.zze().zza(iIntValue).zza(this.zzf.get(Integer.valueOf(iIntValue)).longValue()).zzv()));
            }
        }
        zzaVarZza.zzc(arrayList);
        if (this.zzg == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList(this.zzg.size());
            for (Integer num : this.zzg.keySet()) {
                com.google.android.gms.internal.measurement.zzcc.zzj.zza zzaVarZza2 = com.google.android.gms.internal.measurement.zzcc.zzj.zze().zza(num.intValue());
                List<Long> list = this.zzg.get(num);
                if (list != null) {
                    Collections.sort(list);
                    zzaVarZza2.zza(list);
                }
                arrayList2.add((com.google.android.gms.internal.measurement.zzcc.zzj) ((com.google.android.gms.internal.measurement.zzib) zzaVarZza2.zzv()));
            }
            listEmptyList = arrayList2;
        }
        zzaVarZza.zzd(listEmptyList);
        c0011zzaZzh.zza(zzaVarZza);
        return (com.google.android.gms.internal.measurement.zzcc.zza) ((com.google.android.gms.internal.measurement.zzib) c0011zzaZzh.zzv());
    }

    /* synthetic */ zzq(zzo zzoVar, String str, com.google.android.gms.internal.measurement.zzcc.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, zzr zzrVar) {
        this(zzoVar, str, zziVar, bitSet, bitSet2, map, map2);
    }

    /* synthetic */ zzq(zzo zzoVar, String str, zzr zzrVar) {
        this(zzoVar, str);
    }
}
