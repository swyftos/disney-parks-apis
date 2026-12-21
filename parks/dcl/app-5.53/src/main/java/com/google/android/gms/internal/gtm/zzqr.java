package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
final class zzqr extends zzqq<Object> {
    zzqr() {
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final boolean zze(zzsk zzskVar) {
        return zzskVar instanceof zzrc.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final zzqt<Object> zzr(Object obj) {
        return ((zzrc.zzc) obj).zzbaq;
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final zzqt<Object> zzs(Object obj) {
        zzrc.zzc zzcVar = (zzrc.zzc) obj;
        if (zzcVar.zzbaq.isImmutable()) {
            zzcVar.zzbaq = (zzqt) zzcVar.zzbaq.clone();
        }
        return zzcVar.zzbaq;
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final void zzt(Object obj) {
        zzr(obj).zzmi();
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final <UT, UB> UB zza(zzsy zzsyVar, Object obj, zzqp zzqpVar, zzqt<Object> zzqtVar, UB ub, zztr<UT, UB> zztrVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final int zzb(Map.Entry<?, ?> entry) {
        entry.getKey();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final void zza(zzum zzumVar, Map.Entry<?, ?> entry) throws IOException {
        entry.getKey();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final Object zza(zzqp zzqpVar, zzsk zzskVar, int i) {
        return zzqpVar.zza(zzskVar, i);
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final void zza(zzsy zzsyVar, Object obj, zzqp zzqpVar, zzqt<Object> zzqtVar) throws IOException {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.gtm.zzqq
    final void zza(zzps zzpsVar, Object obj, zzqp zzqpVar, zzqt<Object> zzqtVar) throws IOException {
        throw new NoSuchMethodError();
    }
}
