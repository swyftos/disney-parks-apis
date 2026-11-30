package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzlh extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlh(zzly zzlyVar, zzxn zzxnVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, continuation);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzhk zzhkVar3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        try {
            if (i != 0) {
                if (i != 1) {
                    zzhkVar3 = (zzhk) this.zze;
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzhk zzhkVar4 = (zzhk) this.zza;
                    zzhk zzhkVar5 = (zzhk) this.zze;
                    ResultKt.throwOnFailure(obj);
                    zzhkVar2 = zzhkVar4;
                    zzhkVar = zzhkVar5;
                }
                zzly zzlyVar = this.zzc;
                i.d(zzlyVar.zzD().zzb(), (CoroutineContext) null, (r0) null, new zzlg(zzlyVar, zzhkVar3, (String) obj, null), 3, (Object) null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzibVarZzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzibVarZzp.zzc(zzxnVar, this);
            if (obj != coroutine_suspended) {
                zzhkVar2 = zzhkVar;
            }
            return coroutine_suspended;
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhg) obj).zza(zzhkVar2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzhkVar3 = zzhkVar;
            zzly zzlyVar2 = this.zzc;
            i.d(zzlyVar2.zzD().zzb(), (CoroutineContext) null, (r0) null, new zzlg(zzlyVar2, zzhkVar3, (String) obj, null), 3, (Object) null);
            return Unit.INSTANCE;
        } catch (zzcg e) {
            this.zzc.zzz().a(e);
        }
    }
}
