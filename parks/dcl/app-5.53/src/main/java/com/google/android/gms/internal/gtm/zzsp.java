package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzsp<T> implements zzsz<T> {
    private final zzsk zzbdc;
    private final boolean zzbdd;
    private final zztr<?, ?> zzbdm;
    private final zzqq<?> zzbdn;

    private zzsp(zztr<?, ?> zztrVar, zzqq<?> zzqqVar, zzsk zzskVar) {
        this.zzbdm = zztrVar;
        this.zzbdd = zzqqVar.zze(zzskVar);
        this.zzbdn = zzqqVar;
        this.zzbdc = zzskVar;
    }

    static <T> zzsp<T> zza(zztr<?, ?> zztrVar, zzqq<?> zzqqVar, zzsk zzskVar) {
        return new zzsp<>(zztrVar, zzqqVar, zzskVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final T newInstance() {
        return (T) this.zzbdc.zzph().zzpl();
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final boolean equals(T t, T t2) {
        if (!this.zzbdm.zzag(t).equals(this.zzbdm.zzag(t2))) {
            return false;
        }
        if (this.zzbdd) {
            return this.zzbdn.zzr(t).equals(this.zzbdn.zzr(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final int hashCode(T t) {
        int iHashCode = this.zzbdm.zzag(t).hashCode();
        return this.zzbdd ? (iHashCode * 53) + this.zzbdn.zzr(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zzd(T t, T t2) {
        zztb.zza(this.zzbdm, t, t2);
        if (this.zzbdd) {
            zztb.zza(this.zzbdn, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zza(T t, zzum zzumVar) throws IOException {
        for (T t2 : this.zzbdn.zzr(t)) {
            zzqv zzqvVar = (zzqv) t2.getKey();
            if (zzqvVar.zzoy() != zzul.MESSAGE || zzqvVar.zzoz() || zzqvVar.zzpa()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t2 instanceof zzrp) {
                zzumVar.zza(zzqvVar.zzc(), (Object) ((zzrp) t2).zzpz().zzmv());
            } else {
                zzumVar.zza(zzqvVar.zzc(), t2.getValue());
            }
        }
        zztr<?, ?> zztrVar = this.zzbdm;
        zztrVar.zzc(zztrVar.zzag(t), zzumVar);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zza(T t, zzsy zzsyVar, zzqp zzqpVar) throws IOException {
        boolean zZzoh;
        zztr<?, ?> zztrVar = this.zzbdm;
        zzqq<?> zzqqVar = this.zzbdn;
        Object objZzah = zztrVar.zzah(t);
        zzqt<T> zzqtVarZzs = zzqqVar.zzs(t);
        while (zzsyVar.zzog() != Integer.MAX_VALUE) {
            try {
                int tag = zzsyVar.getTag();
                if (tag != 11) {
                    if ((tag & 7) == 2) {
                        Object objZza = zzqqVar.zza(zzqpVar, this.zzbdc, tag >>> 3);
                        if (objZza != null) {
                            zzqqVar.zza(zzsyVar, objZza, zzqpVar, zzqtVarZzs);
                        } else {
                            zZzoh = zztrVar.zza(objZzah, zzsyVar);
                        }
                    } else {
                        zZzoh = zzsyVar.zzoh();
                    }
                    if (!zZzoh) {
                        zztrVar.zzg(t, objZzah);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    int iZznr = 0;
                    zzps zzpsVarZznq = null;
                    while (zzsyVar.zzog() != Integer.MAX_VALUE) {
                        int tag2 = zzsyVar.getTag();
                        if (tag2 == 16) {
                            iZznr = zzsyVar.zznr();
                            objZza2 = zzqqVar.zza(zzqpVar, this.zzbdc, iZznr);
                        } else if (tag2 == 26) {
                            if (objZza2 != null) {
                                zzqqVar.zza(zzsyVar, objZza2, zzqpVar, zzqtVarZzs);
                            } else {
                                zzpsVarZznq = zzsyVar.zznq();
                            }
                        } else if (!zzsyVar.zzoh()) {
                            break;
                        }
                    }
                    if (zzsyVar.getTag() != 12) {
                        throw zzrk.zzps();
                    }
                    if (zzpsVarZznq != null) {
                        if (objZza2 != null) {
                            zzqqVar.zza(zzpsVarZznq, objZza2, zzqpVar, zzqtVarZzs);
                        } else {
                            zztrVar.zza(objZzah, iZznr, zzpsVarZznq);
                        }
                    }
                }
                zZzoh = true;
                if (!zZzoh) {
                    zztrVar.zzg(t, objZzah);
                    return;
                }
            } catch (Throwable th) {
                zztrVar.zzg(t, objZzah);
                throw th;
            }
        }
        zztrVar.zzg(t, objZzah);
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final void zzt(T t) {
        this.zzbdm.zzt(t);
        this.zzbdn.zzt(t);
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final boolean zzae(T t) {
        return this.zzbdn.zzr(t).isInitialized();
    }

    @Override // com.google.android.gms.internal.gtm.zzsz
    public final int zzad(T t) {
        zztr<?, ?> zztrVar = this.zzbdm;
        int iZzai = zztrVar.zzai(zztrVar.zzag(t));
        return this.zzbdd ? iZzai + this.zzbdn.zzr(t).zzow() : iZzai;
    }
}
