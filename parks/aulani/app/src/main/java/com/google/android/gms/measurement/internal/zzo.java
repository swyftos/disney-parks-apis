package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzna;
import com.google.android.gms.internal.measurement.zznm;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzo extends zzkl {
    private String zzb;
    private Set<Integer> zzc;
    private Map<Integer, zzq> zzd;
    private Long zze;
    private Long zzf;

    zzo(zzkk zzkkVar) {
        super(zzkkVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzkl
    protected final boolean zze() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:289:0x02f2 A[SYNTHETIC] */
    final List<com.google.android.gms.internal.measurement.zzcc.zza> zza(String str, List<com.google.android.gms.internal.measurement.zzcc.zzc> list, List<com.google.android.gms.internal.measurement.zzcc.zzk> list2, Long l, Long l2) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        long jInsertWithOnConflict;
        zzak zzakVar;
        Map map;
        List<com.google.android.gms.internal.measurement.zzbu.zzb> list3;
        com.google.android.gms.internal.measurement.zzcc.zzi zziVar;
        boolean z4;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.zzb = str;
        this.zzc = new HashSet();
        this.zzd = new ArrayMap();
        this.zze = l;
        this.zzf = l2;
        Iterator<com.google.android.gms.internal.measurement.zzcc.zzc> it = list.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(it.next().zzc())) {
                z2 = true;
                break;
            }
        }
        boolean z5 = zzna.zzb() && zzt().zzd(this.zzb, zzaq.zzbf);
        boolean z6 = zzna.zzb() && zzt().zzd(this.zzb, zzaq.zzbe);
        if (z2) {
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
                if (!(sQLiteDatabaseC_ instanceof SQLiteDatabase)) {
                    sQLiteDatabaseC_.update("events", contentValues, "app_id = ?", strArr);
                } else {
                    SQLiteDatabase sQLiteDatabase = sQLiteDatabaseC_;
                    SQLiteInstrumentation.update(sQLiteDatabaseC_, "events", contentValues, "app_id = ?", strArr);
                }
            } catch (SQLiteException e) {
                zzadVarZzi.zzr().zzf().zza("Error resetting session-scoped event counts. appId", zzez.zza(str2), e);
            }
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> mapEmptyMap = Collections.emptyMap();
        if (z6 && z5) {
            mapEmptyMap = zzi().zze(this.zzb);
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.zzbu.zzb>> map2 = mapEmptyMap;
        Map mapZzg = zzi().zzg(this.zzb);
        if ((!(zznm.zzb() && zzt().zzd(this.zzb, zzaq.zzcs)) && mapZzg == null) || mapZzg.isEmpty()) {
            z3 = true;
        } else {
            HashSet hashSet = new HashSet(mapZzg.keySet());
            if (z2) {
                String str3 = this.zzb;
                Preconditions.checkNotEmpty(str3);
                Preconditions.checkNotNull(mapZzg);
                Map arrayMap = new ArrayMap();
                if (!mapZzg.isEmpty()) {
                    Map<Integer, List<Integer>> mapZzf = zzi().zzf(str3);
                    Iterator<Integer> it2 = mapZzg.keySet().iterator();
                    while (it2.hasNext()) {
                        int iIntValue = it2.next().intValue();
                        com.google.android.gms.internal.measurement.zzcc.zzi zziVar2 = mapZzg.get(Integer.valueOf(iIntValue));
                        List<Integer> list4 = mapZzf.get(Integer.valueOf(iIntValue));
                        if (list4 == null || list4.isEmpty()) {
                            arrayMap.put(Integer.valueOf(iIntValue), zziVar2);
                        } else {
                            List<Long> listZza = zzg().zza(zziVar2.zzc(), list4);
                            if (!listZza.isEmpty()) {
                                com.google.android.gms.internal.measurement.zzcc.zzi.zza zzaVarZzb = zziVar2.zzbl().zzb().zzb(listZza);
                                zzaVarZzb.zza().zza(zzg().zza(zziVar2.zza(), list4));
                                for (int i = 0; i < zziVar2.zzf(); i++) {
                                    if (list4.contains(Integer.valueOf(zziVar2.zza(i).zzb()))) {
                                        zzaVarZzb.zza(i);
                                    }
                                }
                                for (int i2 = 0; i2 < zziVar2.zzh(); i2++) {
                                    if (list4.contains(Integer.valueOf(zziVar2.zzb(i2).zzb()))) {
                                        zzaVarZzb.zzb(i2);
                                    }
                                }
                                arrayMap.put(Integer.valueOf(iIntValue), (com.google.android.gms.internal.measurement.zzcc.zzi) ((com.google.android.gms.internal.measurement.zzib) zzaVarZzb.zzv()));
                            }
                        }
                        z = z;
                    }
                }
                z3 = z;
                map = arrayMap;
            } else {
                z3 = true;
                map = mapZzg;
            }
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                int iIntValue2 = ((Integer) it3.next()).intValue();
                com.google.android.gms.internal.measurement.zzcc.zzi zziVar3 = map.get(Integer.valueOf(iIntValue2));
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                ArrayMap arrayMap2 = new ArrayMap();
                if (zziVar3 != null && zziVar3.zzf() != 0) {
                    for (com.google.android.gms.internal.measurement.zzcc.zzb zzbVar : zziVar3.zze()) {
                        if (zzbVar.zza()) {
                            arrayMap2.put(Integer.valueOf(zzbVar.zzb()), zzbVar.zzc() ? Long.valueOf(zzbVar.zzd()) : null);
                        }
                    }
                }
                ArrayMap arrayMap3 = new ArrayMap();
                if (zziVar3 != null && zziVar3.zzh() != 0) {
                    for (com.google.android.gms.internal.measurement.zzcc.zzj zzjVar : zziVar3.zzg()) {
                        if (zzjVar.zza() && zzjVar.zzd() > 0) {
                            arrayMap3.put(Integer.valueOf(zzjVar.zzb()), Long.valueOf(zzjVar.zza(zzjVar.zzd() - 1)));
                        }
                    }
                }
                if (zziVar3 != null) {
                    int i3 = 0;
                    while (i3 < (zziVar3.zzb() << 6)) {
                        if (zzks.zza(zziVar3.zza(), i3)) {
                            zziVar = zziVar3;
                            zzr().zzx().zza("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue2), Integer.valueOf(i3));
                            bitSet2.set(i3);
                            if (zzks.zza(zziVar.zzc(), i3)) {
                                bitSet.set(i3);
                                z4 = z3;
                            }
                            if (!z4) {
                                arrayMap2.remove(Integer.valueOf(i3));
                            }
                            i3++;
                            zziVar3 = zziVar;
                        } else {
                            zziVar = zziVar3;
                        }
                        z4 = false;
                        if (!z4) {
                            arrayMap2.remove(Integer.valueOf(i3));
                        }
                        i3++;
                        zziVar3 = zziVar;
                    }
                }
                com.google.android.gms.internal.measurement.zzcc.zzi zziVar4 = mapZzg.get(Integer.valueOf(iIntValue2));
                if (z6 && z5 && (list3 = map2.get(Integer.valueOf(iIntValue2))) != null && this.zzf != null && this.zze != null) {
                    for (com.google.android.gms.internal.measurement.zzbu.zzb zzbVar2 : list3) {
                        int iZzb = zzbVar2.zzb();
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
                    }
                }
                this.zzd.put(Integer.valueOf(iIntValue2), new zzq(this, this.zzb, zziVar4, bitSet, bitSet2, arrayMap2, arrayMap3, null));
            }
        }
        if (!list.isEmpty()) {
            zzt zztVar = new zzt(this, null);
            ArrayMap arrayMap4 = new ArrayMap();
            Iterator<com.google.android.gms.internal.measurement.zzcc.zzc> it4 = list.iterator();
            while (it4.hasNext()) {
                com.google.android.gms.internal.measurement.zzcc.zzc next = it4.next();
                com.google.android.gms.internal.measurement.zzcc.zzc zzcVarZza = zztVar.zza(this.zzb, next);
                if (zzcVarZza != null) {
                    zzad zzadVarZzi2 = zzi();
                    String str4 = this.zzb;
                    String strZzc = zzcVarZza.zzc();
                    zzak zzakVarZza = zzadVarZzi2.zza(str4, next.zzc());
                    if (zzakVarZza == null) {
                        zzadVarZzi2.zzr().zzi().zza("Event aggregate wasn't created during raw event logging. appId, event", zzez.zza(str4), zzadVarZzi2.zzo().zza(strZzc));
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
                        if ((!zznm.zzb() || !zzt().zzd(this.zzb, zzaq.zzcs)) && arrayMapZzf == null) {
                            arrayMapZzf = new ArrayMap();
                        }
                        arrayMap4.put(strZzc2, arrayMapZzf);
                    }
                    Iterator<Integer> it5 = arrayMapZzf.keySet().iterator();
                    while (it5.hasNext()) {
                        int iIntValue3 = it5.next().intValue();
                        if (this.zzc.contains(Integer.valueOf(iIntValue3))) {
                            zzr().zzx().zza("Skipping failed audience ID", Integer.valueOf(iIntValue3));
                        } else {
                            boolean z7 = z3;
                            for (com.google.android.gms.internal.measurement.zzbu.zzb zzbVar3 : arrayMapZzf.get(Integer.valueOf(iIntValue3))) {
                                zzs zzsVar = new zzs(this, this.zzb, iIntValue3, zzbVar3);
                                boolean zZza = zzsVar.zza(this.zze, this.zzf, zzcVarZza, j, zzakVar, zza(iIntValue3, zzbVar3.zzb()));
                                if (zzt().zzd(this.zzb, zzaq.zzbc) && !zZza) {
                                    this.zzc.add(Integer.valueOf(iIntValue3));
                                    z7 = zZza;
                                    break;
                                }
                                zza(iIntValue3).zza(zzsVar);
                                z7 = zZza;
                            }
                            if (!z7) {
                                this.zzc.add(Integer.valueOf(iIntValue3));
                            }
                        }
                    }
                    it4 = it4;
                    zztVar = zztVar;
                }
            }
        }
        if (!list2.isEmpty()) {
            ArrayMap arrayMap5 = new ArrayMap();
            for (com.google.android.gms.internal.measurement.zzcc.zzk zzkVar : list2) {
                String strZzc3 = zzkVar.zzc();
                ArrayMap arrayMapZzg = (Map) arrayMap5.get(strZzc3);
                if (arrayMapZzg == null) {
                    arrayMapZzg = zzi().zzg(this.zzb, strZzc3);
                    if ((!zznm.zzb() || !zzt().zzd(this.zzb, zzaq.zzcs)) && arrayMapZzg == null) {
                        arrayMapZzg = new ArrayMap();
                    }
                    arrayMap5.put(strZzc3, arrayMapZzg);
                }
                Iterator<Integer> it6 = arrayMapZzg.keySet().iterator();
                while (it6.hasNext()) {
                    int iIntValue4 = it6.next().intValue();
                    if (this.zzc.contains(Integer.valueOf(iIntValue4))) {
                        zzr().zzx().zza("Skipping failed audience ID", Integer.valueOf(iIntValue4));
                        break;
                    }
                    boolean zZza2 = z3;
                    for (com.google.android.gms.internal.measurement.zzbu.zze zzeVar : arrayMapZzg.get(Integer.valueOf(iIntValue4))) {
                        if (zzr().zza(2)) {
                            zzr().zzx().zza("Evaluating filter. audience, filter, property", Integer.valueOf(iIntValue4), zzeVar.zza() ? Integer.valueOf(zzeVar.zzb()) : null, zzo().zzc(zzeVar.zzc()));
                            zzr().zzx().zza("Filter definition", zzg().zza(zzeVar));
                        }
                        if (!zzeVar.zza() || zzeVar.zzb() > 256) {
                            zzr().zzi().zza("Invalid property filter ID. appId, id", zzez.zza(this.zzb), String.valueOf(zzeVar.zza() ? Integer.valueOf(zzeVar.zzb()) : null));
                            zZza2 = false;
                            break;
                        }
                        zzu zzuVar = new zzu(this, this.zzb, iIntValue4, zzeVar);
                        zZza2 = zzuVar.zza(this.zze, this.zzf, zzkVar, zza(iIntValue4, zzeVar.zzb()));
                        if (zzt().zzd(this.zzb, zzaq.zzbc) && !zZza2) {
                            this.zzc.add(Integer.valueOf(iIntValue4));
                            break;
                        }
                        zza(iIntValue4).zza(zzuVar);
                    }
                    if (!zZza2) {
                        this.zzc.add(Integer.valueOf(iIntValue4));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.zzd.keySet();
        setKeySet.removeAll(this.zzc);
        Iterator<Integer> it7 = setKeySet.iterator();
        while (it7.hasNext()) {
            int iIntValue5 = it7.next().intValue();
            com.google.android.gms.internal.measurement.zzcc.zza zzaVarZza = this.zzd.get(Integer.valueOf(iIntValue5)).zza(iIntValue5);
            arrayList.add(zzaVarZza);
            zzad zzadVarZzi3 = zzi();
            String str5 = this.zzb;
            com.google.android.gms.internal.measurement.zzcc.zzi zziVarZzc = zzaVarZza.zzc();
            zzadVarZzi3.zzak();
            zzadVarZzi3.zzd();
            Preconditions.checkNotEmpty(str5);
            Preconditions.checkNotNull(zziVarZzc);
            byte[] bArrZzbi = zziVarZzc.zzbi();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str5);
            contentValues2.put("audience_id", Integer.valueOf(iIntValue5));
            contentValues2.put("current_results", bArrZzbi);
            try {
                SQLiteDatabase sQLiteDatabaseC_2 = zzadVarZzi3.c_();
                if (!(sQLiteDatabaseC_2 instanceof SQLiteDatabase)) {
                    try {
                        jInsertWithOnConflict = sQLiteDatabaseC_2.insertWithOnConflict("audience_filter_values", null, contentValues2, 5);
                    } catch (SQLiteException e2) {
                        e = e2;
                        zzadVarZzi3.zzr().zzf().zza("Error storing filter results. appId", zzez.zza(str5), e);
                    }
                } else {
                    SQLiteDatabase sQLiteDatabase2 = sQLiteDatabaseC_2;
                    jInsertWithOnConflict = SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseC_2, "audience_filter_values", (String) null, contentValues2, 5);
                }
                if (jInsertWithOnConflict == -1) {
                    zzadVarZzi3.zzr().zzf().zza("Failed to insert filter results (got -1). appId", zzez.zza(str5));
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
