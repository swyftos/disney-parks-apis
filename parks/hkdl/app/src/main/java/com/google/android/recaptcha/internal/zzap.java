package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzap extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ zzxp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzap(zzar zzarVar, zzxp zzxpVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzarVar;
        this.zzc = zzxpVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzap zzapVar = new zzap(this.zzb, this.zzc, continuation);
        zzapVar.zzd = obj;
        return zzapVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzgr) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r5).zza(r1.zza(), r4) == r0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                zzgrVar = (zzgr) this.zzd;
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzgrVar = (zzgr) this.zzd;
        zzar zzarVar = this.zzb;
        zzxp zzxpVar = this.zzc;
        this.zzd = zzgrVar;
        this.zza = 1;
        obj = zzarVar.zzf(zzxpVar, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        this.zzd = null;
        this.zza = 2;
    }
}
