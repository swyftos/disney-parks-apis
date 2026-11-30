package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzhx extends SuspendLambda implements Function2 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhx(zzib zzibVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zza = zzibVar;
        this.zzb = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhx(this.zza, this.zzb, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzgr) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws zzcg {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzib zzibVar = this.zza;
        zzbt zzbtVarZza = zzib.zza(zzibVar);
        String str = this.zzb;
        if (!zzbtVarZza.zzd(str)) {
            throw new zzcg(zzce.zzk, zzcd.zzS, null, null, 12, null);
        }
        try {
            String strZza = zzib.zza(zzibVar).zza(str);
            if (strZza != null) {
                return strZza;
            }
            throw new zzcg(zzce.zzk, zzcd.zzS, null, null, 12, null);
        } catch (Exception e) {
            throw new zzcg(zzce.zzk, zzcd.zzR, e.getMessage(), null, 8, null);
        }
    }
}
