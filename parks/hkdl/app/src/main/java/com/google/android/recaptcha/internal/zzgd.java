package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzgd extends SuspendLambda implements Function2 {
    Object zza;
    double zzb;
    int zzc;
    final /* synthetic */ zzge zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgd(zzge zzgeVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzgeVar;
        this.zze = j;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzgd zzgdVar = new zzgd(this.zzd, this.zze, continuation);
        zzgdVar.zzf = obj;
        return zzgdVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b7 A[Catch: zzcg -> 0x0017, PHI: r1 r13
  0x00b7: PHI (r1v6 com.google.android.recaptcha.internal.zzhk) = (r1v5 com.google.android.recaptcha.internal.zzhk), (r1v12 com.google.android.recaptcha.internal.zzhk) binds: [B:33:0x00b5, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]
  0x00b7: PHI (r13v12 java.lang.Object) = (r13v11 java.lang.Object), (r13v0 java.lang.Object) binds: [B:33:0x00b5, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {zzcg -> 0x0017, blocks: (B:7:0x0012, B:37:0x00c5, B:12:0x001e, B:34:0x00b7, B:15:0x0029, B:32:0x00a1, B:18:0x0038, B:29:0x008f, B:26:0x006b), top: B:45:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        double d;
        zzhk zzhkVar2;
        double d2;
        zzhk zzhkVar3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzhkVar = (zzhk) this.zzf;
                zzge zzgeVar = this.zzd;
                if (Intrinsics.areEqual(zzgeVar.zzb, zzdv.zzb) || Intrinsics.areEqual(zzgeVar.zzb, zzdv.zzd)) {
                    return Unit.INSTANCE;
                }
                zzgeVar.zzb = zzdv.zzc;
                double d3 = this.zze;
                zzfp zzfpVar = zzgeVar.zza;
                double d4 = 0.6d * d3;
                this.zzf = zzhkVar;
                this.zza = zzhkVar;
                double d5 = d3 * 0.4d;
                this.zzb = d5;
                this.zzc = 1;
                obj = zzfpVar.zzp((long) d4, this);
                if (obj != coroutine_suspended) {
                    d = d5;
                    zzhkVar2 = zzhkVar;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                d = this.zzb;
                zzhkVar = (zzhk) this.zza;
                zzhkVar2 = (zzhk) this.zzf;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    d2 = this.zzb;
                    zzhkVar3 = (zzhk) this.zzf;
                    ResultKt.throwOnFailure(obj);
                    zzxn zzxnVar = (zzxn) obj;
                    zzge zzgeVar2 = this.zzd;
                    zzgeVar2.zzc = zzxnVar;
                    this.zzf = zzhkVar3;
                    this.zzc = 3;
                    obj = zzgeVar2.zza.zzn(zzxnVar, (long) d2, this);
                    if (obj != coroutine_suspended) {
                        this.zzf = null;
                        this.zzc = 4;
                        if (((zzhg) obj).zza(zzhkVar3, this) == coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzhkVar3 = (zzhk) this.zzf;
                    ResultKt.throwOnFailure(obj);
                    this.zzf = null;
                    this.zzc = 4;
                    if (((zzhg) obj).zza(zzhkVar3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            this.zzd.zzb = zzdv.zzb;
            return Unit.INSTANCE;
            this.zzf = zzhkVar2;
            this.zza = null;
            this.zzb = d;
            this.zzc = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
            if (obj != coroutine_suspended) {
                d2 = d;
                zzhkVar3 = zzhkVar2;
                zzxn zzxnVar2 = (zzxn) obj;
                zzge zzgeVar3 = this.zzd;
                zzgeVar3.zzc = zzxnVar2;
                this.zzf = zzhkVar3;
                this.zzc = 3;
                obj = zzgeVar3.zza.zzn(zzxnVar2, (long) d2, this);
                if (obj != coroutine_suspended) {
                    this.zzf = null;
                    this.zzc = 4;
                    if (((zzhg) obj).zza(zzhkVar3, this) == coroutine_suspended) {
                    }
                    this.zzd.zzb = zzdv.zzb;
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (zzcg e) {
            this.zzd.zzb = zzdv.zzd;
            throw e;
        }
    }
}
