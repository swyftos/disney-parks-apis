package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzfn extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzfp zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfn(zzgr zzgrVar, zzfp zzfpVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgrVar;
        this.zzd = zzfpVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfn(this.zzc, this.zzd, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003e, code lost:
    
        if (r5 == r0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i != 0) {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                zzgrVar = (zzgr) this.zza;
                ResultKt.throwOnFailure(obj);
            }
            return (zzxn) obj;
        }
        ResultKt.throwOnFailure(obj);
        zzgrVar = this.zzc;
        zzfp zzfpVar = this.zzd;
        this.zza = zzgrVar;
        this.zzb = 1;
        obj = new zzhg(new zzez(zzfpVar, null));
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzgrVar.zza(), this);
    }
}
