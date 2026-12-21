package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
final class zzo extends zzkg {
    private String zzb;
    private Set<Integer> zzc;
    private Map<Integer, zzq> zzd;
    private Long zze;
    private Long zzf;

    zzo(zzkj zzkjVar) {
        super(zzkjVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzkg
    protected final boolean zze() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02c6  */
    final List<com.google.android.gms.internal.measurement.zzcb.zza> zza(String str, List<com.google.android.gms.internal.measurement.zzcb.zzc> list, List<com.google.android.gms.internal.measurement.zzcb.zzk> list2, Long l, Long l2) throws Throwable {
        boolean z;
        boolean z2;
        long jInsertWithOnConflict;
        zzak zzakVar;
        Iterator<Integer> it;
        Map map;
        List<com.google.android.gms.internal.measurement.zzbt.zzb> list3;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zzb = str;
        this.zzc = new HashSet();
        this.zzd = new ArrayMap();
        this.zze = l;
        this.zzf = l2;
        Iterator<com.google.android.gms.internal.measurement.zzcb.zzc> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z = false;
                break;
            }
            if ("_s".equals(it2.next().zzc())) {
                z = true;
                break;
            }
        }
        boolean z3 = com.google.android.gms.internal.measurement.zzki.zzb() && zzt().zzd(this.zzb, zzaq.zzbf);
        boolean z4 = com.google.android.gms.internal.measurement.zzki.zzb() && zzt().zzd(this.zzb, zzaq.zzbe);
        if (z) {
            zzad zzadVarZzi = zzi();
            String str2 = this.zzb;
            zzadVarZzi.zzak();
            zzadVarZzi.zzd();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                SQLiteDatabase sQLiteDatabaseC_ = zzadVarZzi.c_();
                String[] strArr = {str2};
                if (sQLiteDatabaseC_ == null) {
                    sQLiteDatabaseC_.update("events", contentValues, "app_id = ?", strArr);
                } else {
                    SQLiteInstrumentation.update(sQLiteDatabaseC_, "events", contentValues, "app_id = ?", strArr);
                }
            } catch (SQLiteException e) {
                zzadVarZzi.zzr().zzf().zza("Error resetting session-scoped event counts. appId", zzeu.zza(str2), e);
            }
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> mapZze = Collections.EMPTY_MAP;
        if (z4 && z3) {
            mapZze = zzi().zze(this.zzb);
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.zzbt.zzb>> map2 = mapZze;
        Map mapZzg = zzi().zzg(this.zzb);
        if ((!(com.google.android.gms.internal.measurement.zzku.zzb() && zzt().zzd(this.zzb, zzaq.zzcs)) && mapZzg == null) || mapZzg.isEmpty()) {
            z2 = true;
        } else {
            HashSet<Integer> hashSet = new HashSet(mapZzg.keySet());
            if (z) {
                String str3 = this.zzb;
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(mapZzg);
                Map arrayMap = new ArrayMap();
                if (!mapZzg.isEmpty()) {
                    Map<Integer, List<Integer>> mapZzf = zzi().zzf(str3);
                    for (Integer num : mapZzg.keySet()) {
                        num.intValue();
                        com.google.android.gms.internal.measurement.zzcb.zzi zziVar = mapZzg.get(num);
                        List<Integer> list4 = mapZzf.get(num);
                        if (list4 == null || list4.isEmpty()) {
                            arrayMap.put(num, zziVar);
                        } else {
                            List<Long> listZza = zzg().zza(zziVar.zzc(), list4);
                            if (!listZza.isEmpty()) {
                                com.google.android.gms.internal.measurement.zzcb.zzi.zza zzaVarZzb = zziVar.zzbl().zzb().zzb(listZza);
                                zzaVarZzb.zza().zza(zzg().zza(zziVar.zza(), list4));
                                for (int i = 0; i < zziVar.zzf(); i++) {
                                    if (list4.contains(Integer.valueOf(zziVar.zza(i).zzb()))) {
                                        zzaVarZzb.zza(i);
                                    }
                                }
                                for (int i2 = 0; i2 < zziVar.zzh(); i2++) {
                                    if (list4.contains(Integer.valueOf(zziVar.zzb(i2).zzb()))) {
                                        zzaVarZzb.zzb(i2);
                                    }
                                }
                                arrayMap.put(num, (com.google.android.gms.internal.measurement.zzcb.zzi) ((com.google.android.gms.internal.measurement.zzfo) zzaVarZzb.zzv()));
                            }
                        }
                    }
                }
                z2 = true;
                map = arrayMap;
            } else {
                z2 = true;
                map = mapZzg;
            }
            for (Integer num2 : hashSet) {
                num2.intValue();
                com.google.android.gms.internal.measurement.zzcb.zzi zziVar2 = map.get(num2);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                ArrayMap arrayMap2 = new ArrayMap();
                if (zziVar2 != null && zziVar2.zzf() != 0) {
                    for (com.google.android.gms.internal.measurement.zzcb.zzb zzbVar : zziVar2.zze()) {
                        if (zzbVar.zza()) {
                            arrayMap2.put(Integer.valueOf(zzbVar.zzb()), zzbVar.zzc() ? Long.valueOf(zzbVar.zzd()) : null);
                        }
                    }
                }
                ArrayMap arrayMap3 = new ArrayMap();
                if (zziVar2 != null && zziVar2.zzh() != 0) {
                    for (com.google.android.gms.internal.measurement.zzcb.zzj zzjVar : zziVar2.zzg()) {
                        if (zzjVar.zza() && zzjVar.zzd() > 0) {
                            arrayMap3.put(Integer.valueOf(zzjVar.zzb()), Long.valueOf(zzjVar.zza(zzjVar.zzd() - 1)));
                        }
                        zziVar2 = zziVar2;
                    }
                }
                com.google.android.gms.internal.measurement.zzcb.zzi zziVar3 = zziVar2;
                if (zziVar3 != null) {
                    for (int i3 = 0; i3 < (zziVar3.zzb() << 6); i3++) {
                        if (zzkn.zza(zziVar3.zza(), i3)) {
                            zzr().zzx().zza("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (zzkn.zza(zziVar3.zzc(), i3)) {
                                bitSet.set(i3);
                            } else {
                                arrayMap2.remove(Integer.valueOf(i3));
                            }
                        } else {
                            arrayMap2.remove(Integer.valueOf(i3));
                        }
                    }
                }
                com.google.android.gms.internal.measurement.zzcb.zzi zziVar4 = mapZzg.get(num2);
                if (z4 && z3 && (list3 = map2.get(num2)) != null && this.zzf != null && this.zze != null) {
                    for (com.google.android.gms.internal.measurement.zzbt.zzb zzbVar2 : list3) {
                        int iZzb = zzbVar2.zzb();
                        Integer num3 = num2;
                        long jLongValue = this.zzf.longValue() / 1000;
                        if (zzbVar2.zzi()) {
                            jLongValue = this.zze.longValue() / 1000;
                        }
                        if (arrayMap2.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap2.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (arrayMap3.containsKey(Integer.valueOf(iZzb))) {
                            arrayMap3.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        num2 = num3;
                    }
                }
                this.zzd.put(num2, new zzq(this, this.zzb, zziVar4, bitSet, bitSet2, arrayMap2, arrayMap3, null));
            }
        }
        if (!list.isEmpty()) {
            zzt zztVar = new zzt(this, null);
            ArrayMap arrayMap4 = new ArrayMap();
            Iterator<com.google.android.gms.internal.measurement.zzcb.zzc> it3 = list.iterator();
            while (it3.hasNext()) {
                com.google.android.gms.internal.measurement.zzcb.zzc next = it3.next();
                com.google.android.gms.internal.measurement.zzcb.zzc zzcVarZza = zztVar.zza(this.zzb, next);
                if (zzcVarZza != null) {
                    zzad zzadVarZzi2 = zzi();
                    String str4 = this.zzb;
                    String strZzc = zzcVarZza.zzc();
                    zzak zzakVarZza = zzadVarZzi2.zza(str4, next.zzc());
                    if (zzakVarZza == null) {
                        zzadVarZzi2.zzr().zzi().zza("Event aggregate wasn't created during raw event logging. appId, event", zzeu.zza(str4), zzadVarZzi2.zzo().zza(strZzc));
                        zzakVar = new zzak(str4, next.zzc(), 1L, 1L, 1L, next.zze(), 0L, null, null, null, null);
                    } else {
                        zzakVar = new zzak(zzakVarZza.zza, zzakVarZza.zzb, zzakVarZza.zzc + 1, zzakVarZza.zzd + 1, zzakVarZza.zze + 1, zzakVarZza.zzf, zzakVarZza.zzg, zzakVarZza.zzh, zzakVarZza.zzi, zzakVarZza.zzj, zzakVarZza.zzk);
                    }
                    zzi().zza(zzakVar);
                    long j = zzakVar.zzc;
                    String strZzc2 = zzcVarZza.zzc();
                    ArrayMap arrayMapZzf = (Map) arrayMap4.get(strZzc2);
                    if (arrayMapZzf == null) {
                        arrayMapZzf = zzi().zzf(this.zzb, strZzc2);
                        if ((!com.google.android.gms.internal.measurement.zzku.zzb() || !zzt().zzd(this.zzb, zzaq.zzcs)) && arrayMapZzf == null) {
                            arrayMapZzf = new ArrayMap();
                        }
                        arrayMap4.put(strZzc2, arrayMapZzf);
                    }
                    Iterator<Integer> it4 = arrayMapZzf.keySet().iterator();
                    while (it4.hasNext()) {
                        Integer next2 = it4.next();
                        int iIntValue = next2.intValue();
                        if (this.zzc.contains(next2)) {
                            zzr().zzx().zza("Skipping failed audience ID", next2);
                        } else {
                            Iterator<com.google.android.gms.internal.measurement.zzbt.zzb> it5 = arrayMapZzf.get(next2).iterator();
                            boolean z5 = z2;
                            while (true) {
                                if (!it5.hasNext()) {
                                    it = it4;
                                    break;
                                }
                                com.google.android.gms.internal.measurement.zzbt.zzb next3 = it5.next();
                                zzs zzsVar = new zzs(this, this.zzb, iIntValue, next3);
                                boolean zZza = zzsVar.zza(this.zze, this.zzf, zzcVarZza, j, zzakVar, zza(iIntValue, next3.zzb()));
                                it = it4;
                                if (zzt().zzd(this.zzb, zzaq.zzbc) && !zZza) {
                                    this.zzc.add(next2);
                                    z5 = zZza;
                                    break;
                                }
                                zza(iIntValue).zza(zzsVar);
                                z5 = zZza;
                                it4 = it;
                            }
                            if (!z5) {
                                this.zzc.add(next2);
                            }
                            it4 = it;
                        }
                    }
                    it3 = it3;
                    zztVar = zztVar;
                }
            }
        }
        if (!list2.isEmpty()) {
            ArrayMap arrayMap5 = new ArrayMap();
            for (com.google.android.gms.internal.measurement.zzcb.zzk zzkVar : list2) {
                String strZzc3 = zzkVar.zzc();
                ArrayMap arrayMapZzg = (Map) arrayMap5.get(strZzc3);
                if (arrayMapZzg == null) {
                    arrayMapZzg = zzi().zzg(this.zzb, strZzc3);
                    if ((!com.google.android.gms.internal.measurement.zzku.zzb() || !zzt().zzd(this.zzb, zzaq.zzcs)) && arrayMapZzg == null) {
                        arrayMapZzg = new ArrayMap();
                    }
                    arrayMap5.put(strZzc3, arrayMapZzg);
                }
                for (Integer num4 : arrayMapZzg.keySet()) {
                    int iIntValue2 = num4.intValue();
                    if (this.zzc.contains(num4)) {
                        zzr().zzx().zza("Skipping failed audience ID", num4);
                        break;
                    }
                    boolean zZza2 = z2;
                    for (com.google.android.gms.internal.measurement.zzbt.zze zzeVar : arrayMapZzg.get(num4)) {
                        if (zzr().zza(2)) {
                            zzr().zzx().zza("Evaluating filter. audience, filter, property", num4, zzeVar.zza() ? Integer.valueOf(zzeVar.zzb()) : null, zzo().zzc(zzeVar.zzc()));
                            zzr().zzx().zza("Filter definition", zzg().zza(zzeVar));
                        }
                        if (!zzeVar.zza() || zzeVar.zzb() > 256) {
                            zzr().zzi().zza("Invalid property filter ID. appId, id", zzeu.zza(this.zzb), String.valueOf(zzeVar.zza() ? Integer.valueOf(zzeVar.zzb()) : null));
                            zZza2 = false;
                            break;
                        }
                        zzu zzuVar = new zzu(this, this.zzb, iIntValue2, zzeVar);
                        zZza2 = zzuVar.zza(this.zze, this.zzf, zzkVar, zza(iIntValue2, zzeVar.zzb()));
                        if (zzt().zzd(this.zzb, zzaq.zzbc) && !zZza2) {
                            this.zzc.add(num4);
                            break;
                        }
                        zza(iIntValue2).zza(zzuVar);
                    }
                    if (!zZza2) {
                        this.zzc.add(num4);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.zzd.keySet();
        setKeySet.removeAll(this.zzc);
        for (Integer num5 : setKeySet) {
            com.google.android.gms.internal.measurement.zzcb.zza zzaVarZza = this.zzd.get(num5).zza(num5.intValue());
            arrayList.add(zzaVarZza);
            zzad zzadVarZzi3 = zzi();
            String str5 = this.zzb;
            com.google.android.gms.internal.measurement.zzcb.zzi zziVarZzc = zzaVarZza.zzc();
            zzadVarZzi3.zzak();
            zzadVarZzi3.zzd();
            Preconditions.checkNotEmpty(str5);
            Preconditions.checkNotNull(zziVarZzc);
            byte[] bArrZzbi = zziVarZzc.zzbi();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str5);
            contentValues2.put("audience_id", num5);
            contentValues2.put("current_results", bArrZzbi);
            try {
                SQLiteDatabase sQLiteDatabaseC_2 = zzadVarZzi3.c_();
                if (sQLiteDatabaseC_2 != null) {
                    jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_2, "audience_filter_values", (String) null, contentValues2, 5);
                } else {
                    try {
                        jInsertWithOnConflict = sQLiteDatabaseC_2.insertWithOnConflict("audience_filter_values", null, contentValues2, 5);
                    } catch (SQLiteException e2) {
                        e = e2;
                        zzadVarZzi3.zzr().zzf().zza("Error storing filter results. appId", zzeu.zza(str5), e);
                    }
                }
                if (jInsertWithOnConflict == -1) {
                    zzadVarZzi3.zzr().zzf().zza("Failed to insert filter results (got -1). appId", zzeu.zza(str5));
                }
            } catch (SQLiteException e3) {
                e = e3;
            }
        }
        return arrayList;
    }

    private final zzq zza(int i) {
        if (this.zzd.containsKey(Integer.valueOf(i))) {
            return this.zzd.get(Integer.valueOf(i));
        }
        zzq zzqVar = new zzq(this, this.zzb, null);
        this.zzd.put(Integer.valueOf(i), zzqVar);
        return zzqVar;
    }

    private final boolean zza(int i, int i2) {
        if (this.zzd.get(Integer.valueOf(i)) == null) {
            return false;
        }
        return this.zzd.get(Integer.valueOf(i)).zzd.get(i2);
    }
}
