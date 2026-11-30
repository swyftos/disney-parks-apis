package com.google.android.recaptcha.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzb(zzg zzgVar, String str, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgVar;
        this.zzc = str;
        this.zzd = j;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzb zzbVar = new zzb(this.zzb, this.zzc, this.zzd, continuation);
        zzbVar.zze = obj;
        return zzbVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r12 != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r12 == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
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
                        ResultKt.throwOnFailure(obj);
                        obj2 = Result.constructor-impl(obj);
                        return Result.box-impl(obj2);
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((zzxx) obj);
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            zzhkVar = (zzhk) this.zze;
            zzg zzgVar = this.zzb;
            String str = this.zzc;
            long j = this.zzd;
            this.zze = zzhkVar;
            this.zza = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzj(), new zzf(j, zzgVar, str, null), null);
            if (zzhfVar != coroutine_suspended) {
                obj = zzhfVar;
            }
            return coroutine_suspended;
            this.zze = null;
            this.zza = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
        } catch (Exception unused) {
            Result.Companion companion = Result.Companion;
            zzg zzgVar2 = this.zzb;
            String str2 = this.zzc;
            this.zze = null;
            this.zza = 3;
            obj = zzgVar2.zza(str2, this);
        }
    }
}
