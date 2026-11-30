package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzkq<T> implements zzlc<T> {
    private final zzkk zza;
    private final zzlu<?, ?> zzb;
    private final boolean zzc;
    private final zziq<?> zzd;

    private zzkq(zzlu<?, ?> zzluVar, zziq<?> zziqVar, zzkk zzkkVar) {
        this.zzb = zzluVar;
        this.zzc = zziqVar.zza(zzkkVar);
        this.zzd = zziqVar;
        this.zza = zzkkVar;
    }

    static <T> zzkq<T> zza(zzlu<?, ?> zzluVar, zziq<?> zziqVar, zzkk zzkkVar) {
        return new zzkq<>(zzluVar, zziqVar, zzkkVar);
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zzb(T t, T t2) {
        zzle.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzle.zza(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zzc(T t) {
        this.zzb.zzd(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final boolean zzd(T t) {
        return this.zzd.zza(t).zzf();
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final T zza() {
        return (T) this.zza.zzq().zze();
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final boolean zza(T t, T t2) {
        if (!this.zzb.zzb(t).equals(this.zzb.zzb(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final int zzb(T t) {
        zzlu<?, ?> zzluVar = this.zzb;
        int iZze = zzluVar.zze(zzluVar.zzb(t));
        return this.zzc ? iZze + this.zzd.zza(t).zzg() : iZze;
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final int zza(T t) {
        int iHashCode = this.zzb.zzb(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zza(T t, zzmr zzmrVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zziw zziwVar = (zziw) entry.getKey();
            if (zziwVar.zzc() == zzmo.MESSAGE && !zziwVar.zzd() && !zziwVar.zze()) {
                if (entry instanceof zzjr) {
                    zzmrVar.zza(zziwVar.zza(), (Object) ((zzjr) entry).zza().zzc());
                } else {
                    zzmrVar.zza(zziwVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zzlu<?, ?> zzluVar = this.zzb;
        zzluVar.zzb(zzluVar.zzb(t), zzmrVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2 A[EDGE_INSN: B:61:0x00c2->B:33:0x00c2 BREAK  A[LOOP:1: B:17:0x0069->B:64:0x0069], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zza(T t, byte[] bArr, int i, int i2, zzhn zzhnVar) throws IOException {
        int iZza;
        zzjb zzjbVar = (zzjb) t;
        zzlx zzlxVarZzb = zzjbVar.zzb;
        if (zzlxVarZzb == zzlx.zza()) {
            zzlxVarZzb = zzlx.zzb();
            zzjbVar.zzb = zzlxVarZzb;
        }
        zzlx zzlxVar = zzlxVarZzb;
        zziu<zzjb.zzf> zziuVarZza = ((zzjb.zzc) t).zza();
        zzjb.zze zzeVar = null;
        while (i < i2) {
            int iZza2 = zzhl.zza(bArr, i, zzhnVar);
            int i3 = zzhnVar.zza;
            if (i3 == 11) {
                int i4 = i2;
                zzhn zzhnVar2 = zzhnVar;
                int i5 = 0;
                zzht zzhtVar = null;
                while (true) {
                    if (iZza2 >= i4) {
                        iZza = iZza2;
                        break;
                    }
                    iZza = zzhl.zza(bArr, iZza2, zzhnVar2);
                    int i6 = zzhnVar2.zza;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 == 2) {
                        if (i8 != 0) {
                            if (i6 != 12) {
                                break;
                                break;
                            }
                            iZza2 = zzhl.zza(i6, bArr, iZza, i4, zzhnVar2);
                        } else {
                            iZza2 = zzhl.zza(bArr, iZza, zzhnVar2);
                            i5 = zzhnVar2.zza;
                            zzeVar = (zzjb.zze) this.zzd.zza(zzhnVar2.zzd, this.zza, i5);
                        }
                    } else {
                        if (i7 == 3) {
                            if (zzeVar != null) {
                                iZza2 = zzhl.zza(zzky.zza().zza((Class) zzeVar.zzc.getClass()), bArr, iZza, i4, zzhnVar2);
                                zziuVarZza.zza(zzeVar.zzd, zzhnVar2.zzc);
                            } else if (i8 == 2) {
                                iZza2 = zzhl.zze(bArr, iZza, zzhnVar2);
                                zzhtVar = (zzht) zzhnVar2.zzc;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iZza2 = zzhl.zza(i6, bArr, iZza, i4, zzhnVar2);
                        }
                    }
                }
                if (zzhtVar != null) {
                    zzlxVar.zza((i5 << 3) | 2, zzhtVar);
                }
                i = iZza;
                i2 = i4;
                zzhnVar = zzhnVar2;
            } else if ((i3 & 7) == 2) {
                zzeVar = (zzjb.zze) this.zzd.zza(zzhnVar.zzd, this.zza, i3 >>> 3);
                if (zzeVar != null) {
                    i = zzhl.zza(zzky.zza().zza((Class) zzeVar.zzc.getClass()), bArr, iZza2, i2, zzhnVar);
                    zziuVarZza.zza(zzeVar.zzd, zzhnVar.zzc);
                } else {
                    i = zzhl.zza(i3, bArr, iZza2, i2, zzlxVar, zzhnVar);
                }
            } else {
                i = zzhl.zza(i3, bArr, iZza2, i2, zzhnVar);
            }
        }
        if (i != i2) {
            throw zzjk.zzg();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.vision.zzlc
    public final void zza(T t, zzld zzldVar, zzio zzioVar) throws IOException {
        boolean zZzc;
        zzlu<?, ?> zzluVar = this.zzb;
        zziq<?> zziqVar = this.zzd;
        Object objZzc = zzluVar.zzc(t);
        zziu<T> zziuVarZzb = zziqVar.zzb(t);
        while (zzldVar.zza() != Integer.MAX_VALUE) {
            try {
                int iZzb = zzldVar.zzb();
                if (iZzb != 11) {
                    if ((iZzb & 7) == 2) {
                        Object objZza = zziqVar.zza(zzioVar, this.zza, iZzb >>> 3);
                        if (objZza != null) {
                            zziqVar.zza(zzldVar, objZza, zzioVar, zziuVarZzb);
                        } else {
                            zZzc = zzluVar.zza(objZzc, zzldVar);
                        }
                    } else {
                        zZzc = zzldVar.zzc();
                    }
                    if (!zZzc) {
                        zzluVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    int iZzo = 0;
                    zzht zzhtVarZzn = null;
                    while (zzldVar.zza() != Integer.MAX_VALUE) {
                        int iZzb2 = zzldVar.zzb();
                        if (iZzb2 == 16) {
                            iZzo = zzldVar.zzo();
                            objZza2 = zziqVar.zza(zzioVar, this.zza, iZzo);
                        } else if (iZzb2 == 26) {
                            if (objZza2 != null) {
                                zziqVar.zza(zzldVar, objZza2, zzioVar, zziuVarZzb);
                            } else {
                                zzhtVarZzn = zzldVar.zzn();
                            }
                        } else if (!zzldVar.zzc()) {
                            break;
                        }
                    }
                    if (zzldVar.zzb() != 12) {
                        throw zzjk.zze();
                    }
                    if (zzhtVarZzn != null) {
                        if (objZza2 != null) {
                            zziqVar.zza(zzhtVarZzn, objZza2, zzioVar, zziuVarZzb);
                        } else {
                            zzluVar.zza(objZzc, iZzo, zzhtVarZzn);
                        }
                    }
                }
                zZzc = true;
                if (!zZzc) {
                    zzluVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzluVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzluVar.zzb(t, objZzc);
    }
}
