package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzeb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeh zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzdw zzd;
    final /* synthetic */ zzdq zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ zzhh zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzeb(zzeh zzehVar, String str, zzdw zzdwVar, zzdq zzdqVar, long j, zzhh zzhhVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzehVar;
        this.zzc = str;
        this.zzd = zzdwVar;
        this.zze = zzdqVar;
        this.zzf = j;
        this.zzg = zzhhVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzeb zzebVar = new zzeb(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, continuation);
        zzebVar.zzh = obj;
        return zzebVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzgr) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (r15 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b0, code lost:
    
        if (r15 == r0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            if (i == 1) {
                zzgrVar = (zzgr) this.zzh;
                ResultKt.throwOnFailure(obj);
                this.zzh = null;
                this.zza = 2;
                obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        zzgrVar = (zzgr) this.zzh;
                        ResultKt.throwOnFailure(obj);
                        this.zzh = null;
                        this.zza = 4;
                        obj = ((zzhg) obj).zza(zzgrVar.zza(), this);
                    }
                    return (zzeq) obj;
                }
                ResultKt.throwOnFailure(obj);
            }
            return (zzeq) obj;
        }
        ResultKt.throwOnFailure(obj);
        zzgrVar = (zzgr) this.zzh;
        zzeh zzehVar = this.zzb;
        zzeq zzeqVar = zzehVar.zzc;
        if (zzeqVar != null) {
            String str = this.zzc;
            this.zzh = zzgrVar;
            this.zza = 1;
            obj = new zzhf(45, new zzeg(zzeqVar, str, null), null);
            if (obj != coroutine_suspended) {
                this.zzh = null;
                this.zza = 2;
                obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            }
        } else {
            zzdw zzgeVar = this.zzd;
            if (zzgeVar == null) {
                String str2 = this.zzc;
                zzdq zzdqVar = this.zze;
                zzfp zzfpVar = new zzfp(str2);
                zzgeVar = Intrinsics.areEqual(zzdqVar, zzdq.zza) ? new zzge(zzfpVar) : new zzgb(zzfpVar, new zzct());
            }
            zzdw zzdwVar = zzgeVar;
            String str3 = this.zzc;
            long j = this.zzf;
            zzhh zzhhVar = this.zzg;
            this.zzh = zzgrVar;
            this.zza = 3;
            obj = new zzhg(new zzee(zzehVar, j, zzdwVar, str3, zzhhVar, null));
            if (obj != coroutine_suspended) {
                this.zzh = null;
                this.zza = 4;
                obj = ((zzhg) obj).zza(zzgrVar.zza(), this);
            }
        }
        return coroutine_suspended;
    }
}
