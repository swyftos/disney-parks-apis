package com.google.android.recaptcha.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.m3;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzd(zzg zzgVar, long j, zzxn zzxnVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgVar;
        this.zzc = j;
        this.zzd = zzxnVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzd zzdVar = new zzd(this.zzb, this.zzc, this.zzd, continuation);
        zzdVar.zze = obj;
        return zzdVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzgr) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (r10 != r0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzgr zzgrVar = (zzgr) this.zze;
                zzg zzgVar = this.zzb;
                if (zzgVar.zzi()) {
                    return Unit.INSTANCE;
                }
                long j = this.zzc;
                zzc zzcVar = new zzc(zzgrVar, zzgVar, this.zzd, null);
                this.zza = 1;
                obj = m3.c(j, zzcVar, this);
            } else {
                if (i != 1) {
                    if (i != 2) {
                        zzcg zzcgVar = (zzcg) this.zze;
                        ResultKt.throwOnFailure(obj);
                        throw zzcgVar;
                    }
                    ResultKt.throwOnFailure(obj);
                    zzg zzgVar2 = this.zzb;
                    zzcg zzcgVar2 = (zzcg) obj;
                    this.zze = zzcgVar2;
                    this.zza = 3;
                    if (zzgVar2.zzc(zzcgVar2, this) != coroutine_suspended) {
                        throw zzcgVar2;
                    }
                    return coroutine_suspended;
                }
                ResultKt.throwOnFailure(obj);
            }
            ResultKt.throwOnFailure(((Result) obj).unbox-impl());
            this.zzb.zza = true;
            return Unit.INSTANCE;
        } catch (Exception e) {
            zzg zzgVar3 = this.zzb;
            zzgVar3.zza = false;
            this.zza = 2;
            obj = zzgVar3.zzf(e, this);
            if (obj != coroutine_suspended) {
            }
        }
    }
}
