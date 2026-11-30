package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzbh extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbo zzc;
    final /* synthetic */ zzhk zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbh(zzbo zzboVar, zzhk zzhkVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzboVar;
        this.zzd = zzhkVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbh(this.zzc, this.zzd, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r4).zza(r1, r3) == r0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i != 0) {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                zzhkVar = (zzhk) this.zza;
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzbo zzboVar = this.zzc;
        zzboVar.zzc = zzbp.zza;
        zzhkVar = this.zzd;
        this.zza = zzhkVar;
        this.zzb = 1;
        obj = zzboVar.zze(this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        this.zza = null;
        this.zzb = 2;
    }
}
