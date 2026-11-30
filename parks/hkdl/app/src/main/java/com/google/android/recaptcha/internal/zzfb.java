package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.f;
import kotlinx.coroutines.i2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzfb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzxn zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfb(zzfp zzfpVar, zzxn zzxnVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfpVar;
        this.zzc = zzxnVar;
        this.zzd = j;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzfb zzfbVar = new zzfb(this.zzb, this.zzc, this.zzd, continuation);
        zzfbVar.zze = obj;
        return zzfbVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r9).zza(r1, r8) == r0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i != 0) {
                if (i == 1) {
                    zzhkVar = (zzhk) this.zze;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        zzcg zzcgVar = (zzcg) this.zze;
                        ResultKt.throwOnFailure(obj);
                        throw zzcgVar;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            zzhkVar = (zzhk) this.zze;
            zzfp zzfpVar = this.zzb;
            zzxn zzxnVar = this.zzc;
            zzfp.zzv(zzxnVar.zzP());
            zzq zzqVarZzb = zzfp.zzb(zzfpVar);
            long j = this.zzd;
            this.zze = zzhkVar;
            this.zza = 1;
            obj = zzqVarZzb.zzc(j, zzxnVar, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            this.zze = null;
            this.zza = 2;
        } catch (zzcg e) {
            zzfp zzfpVar2 = this.zzb;
            i2.i(zzfp.zzf(zzfpVar2).zzd().getCoroutineContext(), (CancellationException) null, 1, (Object) null);
            List list = SequencesKt.toList(i2.m(zzfp.zzf(zzfpVar2).zzd().getCoroutineContext()).getChildren());
            this.zze = e;
            this.zza = 3;
            if (f.c(list, this) != coroutine_suspended) {
                throw e;
            }
        }
    }
}
