package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzay extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzba zzb;
    final /* synthetic */ zzxp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzay(zzba zzbaVar, zzxp zzxpVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbaVar;
        this.zzc = zzxpVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzay zzayVar = new zzay(this.zzb, this.zzc, continuation);
        zzayVar.zzd = obj;
        return zzayVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r9).zza(r1, r8) == r0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                zzhkVar = (zzhk) this.zzd;
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzhkVar = (zzhk) this.zzd;
        zzba zzbaVar = this.zzb;
        if (zzbaVar.zzb.zzb(zzba.zzb(zzbaVar))) {
            zzxp zzxpVar = this.zzc;
            if (zzxpVar.zzf() != 0) {
                zzbaVar.zzd = zzba.zzp(zzxpVar.zzg());
                zzbaVar.zza.zzj(zzxpVar.zzf());
                zzbo zzboVar = zzbaVar.zza;
                this.zzd = zzhkVar;
                this.zza = 1;
                obj = zzboVar.zze(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        }
        zzbaVar.zzo(false);
        throw new zzcg(zzce.zzb, zzcd.zzab, null, null, 12, null);
        this.zzd = null;
        this.zza = 2;
    }
}
