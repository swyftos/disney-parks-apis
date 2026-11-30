package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@17.4.4 */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
final class zzjp<T> implements zzkc<T> {
    private final zzjj zza;
    private final zzku<?, ?> zzb;
    private final boolean zzc;
    private final zzhq<?> zzd;

    private zzjp(zzku<?, ?> zzkuVar, zzhq<?> zzhqVar, zzjj zzjjVar) {
        this.zzb = zzkuVar;
        this.zzc = zzhqVar.zza(zzjjVar);
        this.zzd = zzhqVar;
        this.zza = zzjjVar;
    }

    static <T> zzjp<T> zza(zzku<?, ?> zzkuVar, zzhq<?> zzhqVar, zzjj zzjjVar) {
        return new zzjp<>(zzkuVar, zzhqVar, zzjjVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final T zza() {
        return (T) this.zza.zzbr().zzu();
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final boolean zza(T t, T t2) {
        if (!this.zzb.zzb(t).equals(this.zzb.zzb(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final int zza(T t) {
        int iHashCode = this.zzb.zzb(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zzb(T t, T t2) {
        zzke.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzke.zza(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zza(T t, zzln zzlnVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzht zzhtVar = (zzht) entry.getKey();
            if (zzhtVar.zzc() != zzlo.MESSAGE || zzhtVar.zzd() || zzhtVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zziq) {
                zzlnVar.zza(zzhtVar.zza(), (Object) ((zziq) entry).zza().zzc());
            } else {
                zzlnVar.zza(zzhtVar.zza(), entry.getValue());
            }
        }
        zzku<?, ?> zzkuVar = this.zzb;
        zzkuVar.zzb(zzkuVar.zzb(t), zzlnVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zza(T t, byte[] bArr, int i, int i2, zzgo zzgoVar) throws IOException {
        int iZza;
        zzib zzibVar = (zzib) t;
        zzkt zzktVarZzb = zzibVar.zzb;
        if (zzktVarZzb == zzkt.zza()) {
            zzktVarZzb = zzkt.zzb();
            zzibVar.zzb = zzktVarZzb;
        }
        zzkt zzktVar = zzktVarZzb;
        ((zzib.zzb) t).zza();
        zzib.zzd zzdVar = null;
        while (i < i2) {
            int iZza2 = zzgp.zza(bArr, i, zzgoVar);
            int i3 = zzgoVar.zza;
            if (i3 == 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                zzgo zzgoVar2 = zzgoVar;
                int i5 = 0;
                zzgt zzgtVar = null;
                while (true) {
                    if (iZza2 >= i4) {
                        iZza = iZza2;
                        break;
                    }
                    iZza = zzgp.zza(bArr2, iZza2, zzgoVar2);
                    int i6 = zzgoVar2.zza;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZza2 = zzgp.zza(i6, bArr2, iZza, i4, zzgoVar2);
                        } else {
                            iZza2 = zzgp.zza(bArr2, iZza, zzgoVar2);
                            i5 = zzgoVar2.zza;
                            zzdVar = (zzib.zzd) this.zzd.zza(zzgoVar2.zzd, this.zza, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (zzdVar != null) {
                                zzjy.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i8 == 2) {
                                iZza2 = zzgp.zze(bArr2, iZza, zzgoVar2);
                                zzgtVar = (zzgt) zzgoVar2.zzc;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZza2 = zzgp.zza(i6, bArr2, iZza, i4, zzgoVar2);
                        }
                    }
                }
                if (zzgtVar != null) {
                    zzktVar.zza((i5 << 3) | 2, zzgtVar);
                }
                i = iZza;
                bArr = bArr2;
                i2 = i4;
                zzgoVar = zzgoVar2;
            } else if ((i3 & 7) == 2) {
                zzdVar = (zzib.zzd) this.zzd.zza(zzgoVar.zzd, this.zza, i3 >>> 3);
                if (zzdVar != null) {
                    zzjy.zza();
                    throw new NoSuchMethodError();
                }
                i = zzgp.zza(i3, bArr, iZza2, i2, zzktVar, zzgoVar);
            } else {
                i = zzgp.zza(i3, bArr, iZza2, i2, zzgoVar);
            }
        }
        if (i != i2) {
            throw zzij.zzg();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:45:0x000c->B:53:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zza(T t, zzjz zzjzVar, zzho zzhoVar) throws IOException {
        boolean zZzc;
        zzku<?, ?> zzkuVar = this.zzb;
        zzhq<?> zzhqVar = this.zzd;
        Object objZzc = zzkuVar.zzc(t);
        zzhr<T> zzhrVarZzb = zzhqVar.zzb(t);
        while (zzjzVar.zza() != Integer.MAX_VALUE) {
            try {
                int iZzb = zzjzVar.zzb();
                if (iZzb != 11) {
                    if ((iZzb & 7) == 2) {
                        Object objZza = zzhqVar.zza(zzhoVar, this.zza, iZzb >>> 3);
                        if (objZza != null) {
                            zzhqVar.zza(zzjzVar, objZza, zzhoVar, zzhrVarZzb);
                        } else {
                            zZzc = zzkuVar.zza(objZzc, zzjzVar);
                        }
                    } else {
                        zZzc = zzjzVar.zzc();
                    }
                    if (!zZzc) {
                        zzkuVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    int iZzo = 0;
                    zzgt zzgtVarZzn = null;
                    while (zzjzVar.zza() != Integer.MAX_VALUE) {
                        int iZzb2 = zzjzVar.zzb();
                        if (iZzb2 == 16) {
                            iZzo = zzjzVar.zzo();
                            objZza2 = zzhqVar.zza(zzhoVar, this.zza, iZzo);
                        } else if (iZzb2 == 26) {
                            if (objZza2 != null) {
                                zzhqVar.zza(zzjzVar, objZza2, zzhoVar, zzhrVarZzb);
                            } else {
                                zzgtVarZzn = zzjzVar.zzn();
                            }
                        } else if (!zzjzVar.zzc()) {
                            break;
                        }
                    }
                    if (zzjzVar.zzb() != 12) {
                        throw zzij.zze();
                    }
                    if (zzgtVarZzn != null) {
                        if (objZza2 != null) {
                            zzhqVar.zza(zzgtVarZzn, objZza2, zzhoVar, zzhrVarZzb);
                        } else {
                            zzkuVar.zza(objZzc, iZzo, zzgtVarZzn);
                        }
                    }
                }
                zZzc = true;
                if (!zZzc) {
                    zzkuVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzkuVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzkuVar.zzb(t, objZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final void zzc(T t) {
        this.zzb.zzd(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final boolean zzd(T t) {
        return this.zzd.zza(t).zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    public final int zzb(T t) {
        zzku<?, ?> zzkuVar = this.zzb;
        int iZze = zzkuVar.zze(zzkuVar.zzb(t));
        return this.zzc ? iZze + this.zzd.zza(t).zzg() : iZze;
    }
}
