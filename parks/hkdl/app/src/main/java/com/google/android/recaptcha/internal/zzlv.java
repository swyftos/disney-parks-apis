package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.x;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzlv extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzly zzf;
    final /* synthetic */ zzgr zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlv(zzly zzlyVar, zzgr zzgrVar, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzlyVar;
        this.zzg = zzgrVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzlv(this.zzf, this.zzg, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dd, code lost:
    
        if (r10.zzc(r1, r9) == r0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzly zzlyVar;
        zzdo zzdoVar;
        zzxn zzxnVar;
        zzly zzlyVar2;
        zzgr zzgrVar;
        x xVarZzz;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zze;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzlyVar = this.zzf;
            zzxn zzxnVar2 = zzlyVar.zze;
            if (zzxnVar2 == null) {
                zzxnVar2 = null;
            }
            zzxn zzxnVar3 = zzlyVar.zze;
            if (zzxnVar3 == null) {
                zzxnVar3 = null;
            }
            zzdoVar = new zzdo(zzxnVar3.zzf());
            this.zza = zzlyVar;
            this.zzb = zzlyVar;
            this.zzc = zzxnVar2;
            this.zzd = zzdoVar;
            this.zze = 1;
            Object objZzv = zzlyVar.zzv(this);
            if (objZzv != coroutine_suspended) {
                zzxnVar = zzxnVar2;
                obj = objZzv;
                zzlyVar2 = zzlyVar;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            zzdoVar = (zzdo) this.zzd;
            zzxnVar = (zzxn) this.zzc;
            zzlyVar = (zzly) this.zzb;
            zzlyVar2 = (zzly) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                zzgrVar = (zzgr) this.zza;
                ResultKt.throwOnFailure(obj);
                this.zza = null;
                this.zze = 3;
                if (zzhj.zzc(zzgrVar, (zzhg) obj, this) != coroutine_suspended) {
                    zzly zzlyVar3 = this.zzf;
                    Boxing.boxInt(zzlyVar3.zzz().hashCode());
                    xVarZzz = zzlyVar3.zzz();
                    this.zze = 4;
                    if (xVarZzz.await(this) != coroutine_suspended) {
                        zzdj zzdjVarZzn = this.zzf.zzn();
                        zzmc zzmcVar = zzmc.zzc;
                        this.zze = 5;
                    }
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            if (i == 3) {
                zzly zzlyVar4 = this.zzf;
                Boxing.boxInt(zzlyVar4.zzz().hashCode());
                xVarZzz = zzlyVar4.zzz();
                this.zze = 4;
                if (xVarZzz.await(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 4) {
            }
            zzdj zzdjVarZzn2 = this.zzf.zzn();
            zzmc zzmcVar2 = zzmc.zzc;
            this.zze = 5;
        }
        return Unit.INSTANCE;
        zzlyVar2.zzb = zzlyVar.zzB(zzxnVar, zzdoVar, (WebView) obj);
        zzly zzlyVar5 = this.zzf;
        Boxing.boxInt(zzlyVar5.zzz().hashCode());
        zzlyVar5.zzg.zzd();
        zzlyVar5.zzg.zze();
        zzgrVar = this.zzg;
        zzxn zzxnVar4 = zzlyVar5.zze;
        if (zzxnVar4 == null) {
            zzxnVar4 = null;
        }
        this.zza = zzgrVar;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = 2;
        obj = new zzhg(new zzlh(zzlyVar5, zzxnVar4, null));
        if (obj != coroutine_suspended) {
            this.zza = null;
            this.zze = 3;
            if (zzhj.zzc(zzgrVar, (zzhg) obj, this) != coroutine_suspended) {
                zzly zzlyVar6 = this.zzf;
                Boxing.boxInt(zzlyVar6.zzz().hashCode());
                xVarZzz = zzlyVar6.zzz();
                this.zze = 4;
                if (xVarZzz.await(this) != coroutine_suspended) {
                    zzdj zzdjVarZzn3 = this.zzf.zzn();
                    zzmc zzmcVar3 = zzmc.zzc;
                    this.zze = 5;
                }
            }
        }
        return coroutine_suspended;
    }
}
