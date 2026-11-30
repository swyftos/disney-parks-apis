package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k3;
import kotlinx.coroutines.m3;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzfo extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfo(long j, zzfp zzfpVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = j;
        this.zzc = zzfpVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzfo zzfoVar = new zzfo(this.zzb, this.zzc, continuation);
        zzfoVar.zzd = obj;
        return zzfoVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzgr) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws zzcg {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                zzgr zzgrVar = (zzgr) this.zzd;
                long j = this.zzb;
                zzfn zzfnVar = new zzfn(zzgrVar, this.zzc, null);
                this.zza = 1;
                obj = m3.c(j, zzfnVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (zzxn) obj;
        } catch (k3 e) {
            throw this.zzc.zzt(e, new zzcg(zzce.zzc, zzcd.zzb, e.getMessage(), null, 8, null));
        } catch (zzcg e2) {
            if (Intrinsics.areEqual(e2.zzb(), zzce.zzc)) {
                throw this.zzc.zzt(e2, e2);
            }
            throw e2;
        } catch (Exception e3) {
            throw this.zzc.zzt(e3, new zzcg(zzce.zzc, zzcd.zzaz, e3.getMessage(), null, 8, null));
        }
    }
}
