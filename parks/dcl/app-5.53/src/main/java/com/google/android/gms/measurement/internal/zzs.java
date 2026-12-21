package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzs extends zzv {
    private com.google.android.gms.internal.measurement.zzbt.zzb zzg;
    private final /* synthetic */ zzo zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzs(zzo zzoVar, String str, int i, com.google.android.gms.internal.measurement.zzbt.zzb zzbVar) {
        super(str, i);
        this.zzh = zzoVar;
        this.zzg = zzbVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzv
    final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzv
    final int zza() {
        return this.zzg.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzv
    final boolean zzc() {
        return this.zzg.zzf();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:122:0x0301  */
    /* JADX WARN: Code duplicated, block: B:128:0x0355 A[EDGE_INSN: B:128:0x0355->B:131:0x03a1 BREAK  A[LOOP:0: B:47:0x0117->B:52:0x0148]] */
    /* JADX WARN: Code duplicated, block: B:129:0x037b A[EDGE_INSN: B:129:0x037b->B:131:0x03a1 BREAK  A[LOOP:0: B:47:0x0117->B:52:0x0148]] */
    /* JADX WARN: Code duplicated, block: B:165:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x039f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x03a1 A[EDGE_INSN: B:184:0x03a1->B:131:0x03a1 BREAK  A[LOOP:0: B:47:0x0117->B:52:0x0148], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x03a1 A[EDGE_INSN: B:187:0x03a1->B:131:0x03a1 BREAK  A[LOOP:0: B:47:0x0117->B:52:0x0148], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x030b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x03a1 A[EDGE_INSN: B:194:0x03a1->B:131:0x03a1 BREAK  A[LOOP:0: B:47:0x0117->B:52:0x0148], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0148 A[LOOP:0: B:47:0x0117->B:52:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:62:0x0183  */
    /* JADX WARN: Code duplicated, block: B:63:0x018c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x020c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0232  */
    /* JADX WARN: Code duplicated, block: B:93:0x0265  */
    /* JADX WARN: Code duplicated, block: B:96:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    final boolean zza(Long l, Long l2, com.google.android.gms.internal.measurement.zzcb.zzc zzcVar, long j, zzak zzakVar, boolean z) {
        HashSet hashSet;
        Iterator<com.google.android.gms.internal.measurement.zzbt.zzc> it;
        ArrayMap arrayMap;
        Iterator<com.google.android.gms.internal.measurement.zzcb.zze> it2;
        Iterator<com.google.android.gms.internal.measurement.zzbt.zzc> it3;
        com.google.android.gms.internal.measurement.zzbt.zzc next;
        boolean z2;
        String strZzh;
        Object obj;
        Boolean boolZza;
        Boolean boolZza2;
        String str;
        Boolean boolZza3;
        com.google.android.gms.internal.measurement.zzcb.zze next2;
        Long lValueOf;
        Double dValueOf;
        com.google.android.gms.internal.measurement.zzbt.zzc next3;
        Object[] objArr = com.google.android.gms.internal.measurement.zzki.zzb() && this.zzh.zzt().zzd(this.zza, zzaq.zzbf);
        long j2 = this.zzg.zzk() ? zzakVar.zze : j;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (this.zzh.zzr().zza(2)) {
            this.zzh.zzr().zzx().zza("Evaluating filter. audience, filter, event", Integer.valueOf(this.zzb), this.zzg.zza() ? Integer.valueOf(this.zzg.zzb()) : null, this.zzh.zzo().zza(this.zzg.zzc()));
            this.zzh.zzr().zzx().zza("Filter definition", this.zzh.zzg().zza(this.zzg));
        }
        if (!this.zzg.zza() || this.zzg.zzb() > 256) {
            this.zzh.zzr().zzi().zza("Invalid event filter ID. appId, id", zzeu.zza(this.zza), String.valueOf(this.zzg.zza() ? Integer.valueOf(this.zzg.zzb()) : null));
            return !this.zzh.zzt().zzd(this.zza, zzaq.zzbc);
        }
        Object[] objArr2 = this.zzg.zzh() || this.zzg.zzi() || this.zzg.zzk();
        if (z && objArr2 == false) {
            this.zzh.zzr().zzx().zza("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zza() ? Integer.valueOf(this.zzg.zzb()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.zzbt.zzb zzbVar = this.zzg;
        String strZzc = zzcVar.zzc();
        if (zzbVar.zzf()) {
            Boolean boolZza4 = zzv.zza(j2, zzbVar.zzg());
            if (boolZza4 != null) {
                if (!boolZza4.booleanValue()) {
                    bool = Boolean.FALSE;
                } else {
                    hashSet = new HashSet();
                    it = zzbVar.zzd().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next3 = it.next();
                            if (next3.zzh().isEmpty()) {
                                this.zzh.zzr().zzi().zza("null or empty param name in filter. event", this.zzh.zzo().zza(strZzc));
                                break;
                            }
                            hashSet.add(next3.zzh());
                        } else {
                            arrayMap = new ArrayMap();
                            it2 = zzcVar.zza().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (!hashSet.contains(next2.zzb())) {
                                        if (next2.zze()) {
                                            String strZzb = next2.zzb();
                                            if (next2.zze()) {
                                                lValueOf = Long.valueOf(next2.zzf());
                                            } else {
                                                lValueOf = null;
                                            }
                                            arrayMap.put(strZzb, lValueOf);
                                        } else if (next2.zzi()) {
                                            String strZzb2 = next2.zzb();
                                            if (next2.zzi()) {
                                                dValueOf = Double.valueOf(next2.zzj());
                                            } else {
                                                dValueOf = null;
                                            }
                                            arrayMap.put(strZzb2, dValueOf);
                                        } else if (next2.zzc()) {
                                            arrayMap.put(next2.zzb(), next2.zzd());
                                        } else {
                                            this.zzh.zzr().zzi().zza("Unknown value for param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(next2.zzb()));
                                            break;
                                        }
                                    }
                                } else {
                                    it3 = zzbVar.zzd().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            next = it3.next();
                                            if (next.zze()) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            strZzh = next.zzh();
                                            if (strZzh.isEmpty()) {
                                                this.zzh.zzr().zzi().zza("Event has empty param name. event", this.zzh.zzo().zza(strZzc));
                                                break;
                                            }
                                            obj = arrayMap.get(strZzh);
                                            if (obj instanceof Long) {
                                                if (!next.zzc()) {
                                                    this.zzh.zzr().zzi().zza("No number filter for long param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                    break;
                                                }
                                                boolZza = zzv.zza(((Long) obj).longValue(), next.zzd());
                                                if (boolZza != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolZza.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else if (obj instanceof Double) {
                                                if (!next.zzc()) {
                                                    this.zzh.zzr().zzi().zza("No number filter for double param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                    break;
                                                }
                                                boolZza2 = zzv.zza(((Double) obj).doubleValue(), next.zzd());
                                                if (boolZza2 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolZza2.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            } else {
                                                if (obj instanceof String) {
                                                    if (obj == null) {
                                                        this.zzh.zzr().zzx().zza("Missing param for filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                        bool = Boolean.FALSE;
                                                        break;
                                                    }
                                                    this.zzh.zzr().zzi().zza("Unknown param type. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                    break;
                                                }
                                                if (next.zza()) {
                                                    boolZza3 = zzv.zza((String) obj, next.zzb(), this.zzh.zzr());
                                                } else if (next.zzc()) {
                                                    str = (String) obj;
                                                    if (zzkn.zza(str)) {
                                                        boolZza3 = zzv.zza(str, next.zzd());
                                                    } else {
                                                        this.zzh.zzr().zzi().zza("Invalid param value for number filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                        break;
                                                    }
                                                } else {
                                                    this.zzh.zzr().zzi().zza("No filter for String param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                    break;
                                                }
                                                if (boolZza3 != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolZza3.booleanValue() == z2) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                            }
                                        } else {
                                            bool = Boolean.TRUE;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            hashSet = new HashSet();
            it = zzbVar.zzd().iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (next3.zzh().isEmpty()) {
                        this.zzh.zzr().zzi().zza("null or empty param name in filter. event", this.zzh.zzo().zza(strZzc));
                        break;
                    }
                    hashSet.add(next3.zzh());
                } else {
                    arrayMap = new ArrayMap();
                    it2 = zzcVar.zza().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (!hashSet.contains(next2.zzb())) {
                                if (next2.zze()) {
                                    String strZzb3 = next2.zzb();
                                    if (next2.zze()) {
                                        lValueOf = Long.valueOf(next2.zzf());
                                    } else {
                                        lValueOf = null;
                                    }
                                    arrayMap.put(strZzb3, lValueOf);
                                } else if (next2.zzi()) {
                                    String strZzb4 = next2.zzb();
                                    if (next2.zzi()) {
                                        dValueOf = Double.valueOf(next2.zzj());
                                    } else {
                                        dValueOf = null;
                                    }
                                    arrayMap.put(strZzb4, dValueOf);
                                } else if (next2.zzc()) {
                                    arrayMap.put(next2.zzb(), next2.zzd());
                                } else {
                                    this.zzh.zzr().zzi().zza("Unknown value for param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(next2.zzb()));
                                    break;
                                }
                            }
                        } else {
                            it3 = zzbVar.zzd().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (next.zze() || !next.zzf()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    strZzh = next.zzh();
                                    if (strZzh.isEmpty()) {
                                        this.zzh.zzr().zzi().zza("Event has empty param name. event", this.zzh.zzo().zza(strZzc));
                                        break;
                                    }
                                    obj = arrayMap.get(strZzh);
                                    if (obj instanceof Long) {
                                        if (!next.zzc()) {
                                            this.zzh.zzr().zzi().zza("No number filter for long param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            break;
                                        }
                                        boolZza = zzv.zza(((Long) obj).longValue(), next.zzd());
                                        if (boolZza != null) {
                                            break;
                                        }
                                        if (boolZza.booleanValue() == z2) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    } else if (obj instanceof Double) {
                                        if (!next.zzc()) {
                                            this.zzh.zzr().zzi().zza("No number filter for double param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            break;
                                        }
                                        boolZza2 = zzv.zza(((Double) obj).doubleValue(), next.zzd());
                                        if (boolZza2 != null) {
                                            break;
                                        }
                                        if (boolZza2.booleanValue() == z2) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    } else {
                                        if (obj instanceof String) {
                                            if (obj == null) {
                                                this.zzh.zzr().zzx().zza("Missing param for filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            this.zzh.zzr().zzi().zza("Unknown param type. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            break;
                                        }
                                        if (next.zza()) {
                                            boolZza3 = zzv.zza((String) obj, next.zzb(), this.zzh.zzr());
                                        } else if (next.zzc()) {
                                            str = (String) obj;
                                            if (zzkn.zza(str)) {
                                                boolZza3 = zzv.zza(str, next.zzd());
                                            } else {
                                                this.zzh.zzr().zzi().zza("Invalid param value for number filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                break;
                                            }
                                        } else {
                                            this.zzh.zzr().zzi().zza("No filter for String param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            break;
                                        }
                                        if (boolZza3 != null) {
                                            break;
                                        }
                                        if (boolZza3.booleanValue() == z2) {
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                    }
                                } else {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.zzh.zzr().zzx().zza("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.zzc = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.zzd = bool2;
        if (objArr2 != false && zzcVar.zzd()) {
            Long lValueOf2 = Long.valueOf(zzcVar.zze());
            if (this.zzg.zzi()) {
                if (objArr != false && this.zzg.zzf()) {
                    lValueOf2 = l;
                }
                this.zzf = lValueOf2;
            } else {
                if (objArr != false && this.zzg.zzf()) {
                    lValueOf2 = l2;
                }
                this.zze = lValueOf2;
            }
        }
        return true;
    }
}
