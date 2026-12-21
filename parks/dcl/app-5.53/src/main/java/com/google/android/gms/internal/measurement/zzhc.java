package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.3 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzhc<T> implements zzhp<T> {
    private final zzgw zza;
    private final zzih<?, ?> zzb;
    private final boolean zzc;
    private final zzfd<?> zzd;

    private zzhc(zzih<?, ?> zzihVar, zzfd<?> zzfdVar, zzgw zzgwVar) {
        this.zzb = zzihVar;
        this.zzc = zzfdVar.zza(zzgwVar);
        this.zzd = zzfdVar;
        this.zza = zzgwVar;
    }

    static <T> zzhc<T> zza(zzih<?, ?> zzihVar, zzfd<?> zzfdVar, zzgw zzgwVar) {
        return new zzhc<>(zzihVar, zzfdVar, zzgwVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final T zza() {
        return (T) this.zza.zzbr().zzu();
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final boolean zza(T t, T t2) {
        if (!this.zzb.zzb(t).equals(this.zzb.zzb(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final int zza(T t) {
        int iHashCode = this.zzb.zzb(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zzb(T t, T t2) {
        zzhr.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzhr.zza(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zza(T t, zzja zzjaVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzfg zzfgVar = (zzfg) entry.getKey();
            if (zzfgVar.zzc() != zzjb.MESSAGE || zzfgVar.zzd() || zzfgVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzgd) {
                zzjaVar.zza(zzfgVar.zza(), (Object) ((zzgd) entry).zza().zzc());
            } else {
                zzjaVar.zza(zzfgVar.zza(), entry.getValue());
            }
        }
        zzih<?, ?> zzihVar = this.zzb;
        zzihVar.zzb(zzihVar.zzb(t), zzjaVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zza(T t, byte[] bArr, int i, int i2, zzeb zzebVar) throws IOException {
        int iZza;
        zzfo zzfoVar = (zzfo) t;
        zzig zzigVarZzb = zzfoVar.zzb;
        if (zzigVarZzb == zzig.zza()) {
            zzigVarZzb = zzig.zzb();
            zzfoVar.zzb = zzigVarZzb;
        }
        zzig zzigVar = zzigVarZzb;
        ((zzfo.zzb) t).zza();
        zzfo.zzd zzdVar = null;
        while (i < i2) {
            int iZza2 = zzec.zza(bArr, i, zzebVar);
            int i3 = zzebVar.zza;
            if (i3 == 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                zzeb zzebVar2 = zzebVar;
                int i5 = 0;
                zzeg zzegVar = null;
                while (true) {
                    if (iZza2 >= i4) {
                        iZza = iZza2;
                        break;
                    }
                    iZza = zzec.zza(bArr2, iZza2, zzebVar2);
                    int i6 = zzebVar2.zza;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZza2 = zzec.zza(i6, bArr2, iZza, i4, zzebVar2);
                        } else {
                            iZza2 = zzec.zza(bArr2, iZza, zzebVar2);
                            i5 = zzebVar2.zza;
                            zzdVar = (zzfo.zzd) this.zzd.zza(zzebVar2.zzd, this.zza, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (zzdVar != null) {
                                zzhl.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i8 == 2) {
                                iZza2 = zzec.zze(bArr2, iZza, zzebVar2);
                                zzegVar = (zzeg) zzebVar2.zzc;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZza2 = zzec.zza(i6, bArr2, iZza, i4, zzebVar2);
                        }
                    }
                }
                if (zzegVar != null) {
                    zzigVar.zza((i5 << 3) | 2, zzegVar);
                }
                i = iZza;
                bArr = bArr2;
                i2 = i4;
                zzebVar = zzebVar2;
            } else if ((i3 & 7) == 2) {
                zzdVar = (zzfo.zzd) this.zzd.zza(zzebVar.zzd, this.zza, i3 >>> 3);
                if (zzdVar != null) {
                    zzhl.zza();
                    throw new NoSuchMethodError();
                }
                i = zzec.zza(i3, bArr, iZza2, i2, zzigVar, zzebVar);
            } else {
                i = zzec.zza(i3, bArr, iZza2, i2, zzebVar);
            }
        }
        if (i != i2) {
            throw zzfw.zzg();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zza(T t, zzhm zzhmVar, zzfb zzfbVar) throws IOException {
        boolean zZzc;
        zzih<?, ?> zzihVar = this.zzb;
        zzfd<?> zzfdVar = this.zzd;
        Object objZzc = zzihVar.zzc(t);
        zzfe<T> zzfeVarZzb = zzfdVar.zzb(t);
        while (zzhmVar.zza() != Integer.MAX_VALUE) {
            try {
                int iZzb = zzhmVar.zzb();
                if (iZzb != 11) {
                    if ((iZzb & 7) == 2) {
                        Object objZza = zzfdVar.zza(zzfbVar, this.zza, iZzb >>> 3);
                        if (objZza != null) {
                            zzfdVar.zza(zzhmVar, objZza, zzfbVar, zzfeVarZzb);
                        } else {
                            zZzc = zzihVar.zza(objZzc, zzhmVar);
                        }
                    } else {
                        zZzc = zzhmVar.zzc();
                    }
                    if (!zZzc) {
                        zzihVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    int iZzo = 0;
                    zzeg zzegVarZzn = null;
                    while (zzhmVar.zza() != Integer.MAX_VALUE) {
                        int iZzb2 = zzhmVar.zzb();
                        if (iZzb2 == 16) {
                            iZzo = zzhmVar.zzo();
                            objZza2 = zzfdVar.zza(zzfbVar, this.zza, iZzo);
                        } else if (iZzb2 == 26) {
                            if (objZza2 != null) {
                                zzfdVar.zza(zzhmVar, objZza2, zzfbVar, zzfeVarZzb);
                            } else {
                                zzegVarZzn = zzhmVar.zzn();
                            }
                        } else if (!zzhmVar.zzc()) {
                            break;
                        }
                    }
                    if (zzhmVar.zzb() != 12) {
                        throw zzfw.zze();
                    }
                    if (zzegVarZzn != null) {
                        if (objZza2 != null) {
                            zzfdVar.zza(zzegVarZzn, objZza2, zzfbVar, zzfeVarZzb);
                        } else {
                            zzihVar.zza(objZzc, iZzo, zzegVarZzn);
                        }
                    }
                }
                zZzc = true;
                if (!zZzc) {
                    zzihVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzihVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzihVar.zzb(t, objZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final void zzc(T t) {
        this.zzb.zzd(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final boolean zzd(T t) {
        return this.zzd.zza(t).zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzhp
    public final int zzb(T t) {
        zzih<?, ?> zzihVar = this.zzb;
        int iZze = zzihVar.zze(zzihVar.zzb(t));
        return this.zzc ? iZze + this.zzd.zza(t).zzg() : iZze;
    }
}
