package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.k3;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzet extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzet(zzfp zzfpVar, String str, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfpVar;
        this.zzc = str;
        this.zzd = j;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzet zzetVar = new zzet(this.zzb, this.zzc, this.zzd, continuation);
        zzetVar.zze = obj;
        return zzetVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzgr) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i != 0) {
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzgrVar = (zzgr) this.zze;
                    ResultKt.throwOnFailure(obj);
                }
                return (zzxx) obj;
            }
            ResultKt.throwOnFailure(obj);
            zzgrVar = (zzgr) this.zze;
            zzq zzqVarZzb = zzfp.zzb(this.zzb);
            String str = this.zzc;
            long j = this.zzd;
            this.zze = zzgrVar;
            this.zza = 1;
            obj = zzqVarZzb.zzb(str, j, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            this.zze = null;
            this.zza = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (zzxx) obj;
        } catch (zzcg e) {
            throw e;
        } catch (Exception e2) {
            throw new zzcg(zzce.zzb, zzcd.zzaa, e2.getMessage(), null, 8, null);
        } catch (k3 e3) {
            throw new zzcg(zzce.zzb, zzcd.zzb, e3.getMessage(), null, 8, null);
        }
    }
}
