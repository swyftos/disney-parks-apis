package com.google.android.gms.measurement.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzna;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzs extends zzv {
    private com.google.android.gms.internal.measurement.zzbu.zzb zzg;
    private final /* synthetic */ zzo zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzs(zzo zzoVar, String str, int i, com.google.android.gms.internal.measurement.zzbu.zzb zzbVar) {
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

    /* JADX WARN: Code duplicated, block: B:104:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:114:0x02da  */
    /* JADX WARN: Code duplicated, block: B:115:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x0305  */
    /* JADX WARN: Code duplicated, block: B:128:0x0359 A[EDGE_INSN: B:128:0x0359->B:131:0x03a3 BREAK  A[LOOP:0: B:47:0x0120->B:52:0x0150]] */
    /* JADX WARN: Code duplicated, block: B:129:0x037d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x03a3 A[EDGE_INSN: B:179:0x03a3->B:131:0x03a3 BREAK  A[LOOP:0: B:47:0x0120->B:52:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0291 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x03a3 A[EDGE_INSN: B:188:0x03a3->B:131:0x03a3 BREAK  A[LOOP:0: B:47:0x0120->B:52:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0332 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x03a3 A[EDGE_INSN: B:195:0x03a3->B:131:0x03a3 BREAK  A[LOOP:0: B:47:0x0120->B:52:0x0150], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x0150 A[LOOP:0: B:47:0x0120->B:52:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x018b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0194  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:79:0x0200  */
    /* JADX WARN: Code duplicated, block: B:84:0x0214  */
    /* JADX WARN: Code duplicated, block: B:88:0x023a  */
    /* JADX WARN: Code duplicated, block: B:93:0x026d  */
    /* JADX WARN: Code duplicated, block: B:96:0x027f  */
    final boolean zza(Long l, Long l2, com.google.android.gms.internal.measurement.zzcc.zzc zzcVar, long j, zzak zzakVar, boolean z) {
        HashSet hashSet;
        Iterator<com.google.android.gms.internal.measurement.zzbu.zzc> it;
        ArrayMap arrayMap;
        Iterator<com.google.android.gms.internal.measurement.zzcc.zze> it2;
        Iterator<com.google.android.gms.internal.measurement.zzbu.zzc> it3;
        com.google.android.gms.internal.measurement.zzbu.zzc next;
        boolean z2;
        String strZzh;
        Object obj;
        Boolean boolZza;
        Boolean boolZza2;
        String str;
        Boolean boolZza3;
        com.google.android.gms.internal.measurement.zzcc.zze next2;
        Long lValueOf;
        Double dValueOf;
        com.google.android.gms.internal.measurement.zzbu.zzc next3;
        Boolean bool = false;
        boolean z3 = zzna.zzb() && this.zzh.zzt().zzd(this.zza, zzaq.zzbf);
        long j2 = this.zzg.zzk() ? zzakVar.zze : j;
        if (this.zzh.zzr().zza(2)) {
            this.zzh.zzr().zzx().zza("Evaluating filter. audience, filter, event", Integer.valueOf(this.zzb), this.zzg.zza() ? Integer.valueOf(this.zzg.zzb()) : null, this.zzh.zzo().zza(this.zzg.zzc()));
            this.zzh.zzr().zzx().zza("Filter definition", this.zzh.zzg().zza(this.zzg));
        }
        if (!this.zzg.zza() || this.zzg.zzb() > 256) {
            this.zzh.zzr().zzi().zza("Invalid event filter ID. appId, id", zzez.zza(this.zza), String.valueOf(this.zzg.zza() ? Integer.valueOf(this.zzg.zzb()) : null));
            return !this.zzh.zzt().zzd(this.zza, zzaq.zzbc);
        }
        boolean z4 = this.zzg.zzh() || this.zzg.zzi() || this.zzg.zzk();
        if (z && !z4) {
            this.zzh.zzr().zzx().zza("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzb), this.zzg.zza() ? Integer.valueOf(this.zzg.zzb()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.zzbu.zzb zzbVar = this.zzg;
        String strZzc = zzcVar.zzc();
        if (zzbVar.zzf()) {
            Boolean boolZza4 = zza(j2, zzbVar.zzg());
            if (boolZza4 == null) {
                bool = null;
                break;
            }
            if (boolZza4.booleanValue()) {
                hashSet = new HashSet();
                it = zzbVar.zzd().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (next3.zzh().isEmpty()) {
                            this.zzh.zzr().zzi().zza("null or empty param name in filter. event", this.zzh.zzo().zza(strZzc));
                        } else {
                            hashSet.add(next3.zzh());
                        }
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
                                        } else {
                                            obj = arrayMap.get(strZzh);
                                            if (obj instanceof Long) {
                                                if (!next.zzc()) {
                                                    this.zzh.zzr().zzi().zza("No number filter for long param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                } else {
                                                    boolZza = zza(((Long) obj).longValue(), next.zzd());
                                                    if (boolZza == null) {
                                                        if (boolZza.booleanValue() == z2) {
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else if (obj instanceof Double) {
                                                if (!next.zzc()) {
                                                    this.zzh.zzr().zzi().zza("No number filter for double param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                } else {
                                                    boolZza2 = zza(((Double) obj).doubleValue(), next.zzd());
                                                    if (boolZza2 == null) {
                                                        if (boolZza2.booleanValue() == z2) {
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else if (obj instanceof String) {
                                                if (next.zza()) {
                                                    boolZza3 = zza((String) obj, next.zzb(), this.zzh.zzr());
                                                } else if (next.zzc()) {
                                                    str = (String) obj;
                                                    if (zzks.zza(str)) {
                                                        boolZza3 = zza(str, next.zzd());
                                                    } else {
                                                        this.zzh.zzr().zzi().zza("Invalid param value for number filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                    }
                                                } else {
                                                    this.zzh.zzr().zzi().zza("No filter for String param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                }
                                                if (boolZza3 == null) {
                                                    if (boolZza3.booleanValue() == z2) {
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                if (obj == null) {
                                                    this.zzh.zzr().zzx().zza("Missing param for filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                    break;
                                                }
                                                this.zzh.zzr().zzi().zza("Unknown param type. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            }
                                        }
                                    } else {
                                        bool = true;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    bool = null;
                    break;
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
                    } else {
                        hashSet.add(next3.zzh());
                    }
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
                                    } else {
                                        obj = arrayMap.get(strZzh);
                                        if (obj instanceof Long) {
                                            if (!next.zzc()) {
                                                this.zzh.zzr().zzi().zza("No number filter for long param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            } else {
                                                boolZza = zza(((Long) obj).longValue(), next.zzd());
                                                if (boolZza == null) {
                                                    if (boolZza.booleanValue() == z2) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else if (obj instanceof Double) {
                                            if (!next.zzc()) {
                                                this.zzh.zzr().zzi().zza("No number filter for double param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            } else {
                                                boolZza2 = zza(((Double) obj).doubleValue(), next.zzd());
                                                if (boolZza2 == null) {
                                                    if (boolZza2.booleanValue() == z2) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else if (obj instanceof String) {
                                            if (next.zza()) {
                                                boolZza3 = zza((String) obj, next.zzb(), this.zzh.zzr());
                                            } else if (next.zzc()) {
                                                str = (String) obj;
                                                if (zzks.zza(str)) {
                                                    boolZza3 = zza(str, next.zzd());
                                                } else {
                                                    this.zzh.zzr().zzi().zza("Invalid param value for number filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                }
                                            } else {
                                                this.zzh.zzr().zzi().zza("No filter for String param. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                            }
                                            if (boolZza3 == null) {
                                                if (boolZza3.booleanValue() == z2) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            if (obj == null) {
                                                this.zzh.zzr().zzx().zza("Missing param for filter. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                                break;
                                            }
                                            this.zzh.zzr().zzi().zza("Unknown param type. event, param", this.zzh.zzo().zza(strZzc), this.zzh.zzo().zzb(strZzh));
                                        }
                                    }
                                } else {
                                    bool = true;
                                    break;
                                }
                            }
                        }
                    }
                }
                bool = null;
                break;
            }
        }
        this.zzh.zzr().zzx().zza("Event filter result", bool == null ? "null" : bool);
        if (bool == null) {
            return false;
        }
        this.zzc = true;
        if (!bool.booleanValue()) {
            return true;
        }
        this.zzd = true;
        if (z4 && zzcVar.zzd()) {
            Long lValueOf2 = Long.valueOf(zzcVar.zze());
            if (this.zzg.zzi()) {
                if (z3 && this.zzg.zzf()) {
                    lValueOf2 = l;
                }
                this.zzf = lValueOf2;
            } else {
                if (z3 && this.zzg.zzf()) {
                    lValueOf2 = l2;
                }
                this.zze = lValueOf2;
            }
        }
        return true;
    }
}
