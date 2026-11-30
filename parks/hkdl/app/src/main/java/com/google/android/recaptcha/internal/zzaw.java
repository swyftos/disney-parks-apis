package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzaw extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzhk zzc;
    final /* synthetic */ zzba zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaw(zzhk zzhkVar, zzba zzbaVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzhkVar;
        this.zzd = zzbaVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzaw(this.zzc, this.zzd, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        try {
            if (i != 0) {
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzhkVar = (zzhk) this.zza;
                    ResultKt.throwOnFailure(obj);
                }
                zzba zzbaVar = this.zzd;
                zzyu zzyuVarZzf = zzyx.zzf();
                zzyv zzyvVarZzf = zzyw.zzf();
                zzyvVarZzf.zzw((String) obj);
                zzyuVarZzf.zzf((zzyw) zzyvVarZzf.zzk());
                return zzas.zzb(zzbaVar, (zzyx) zzyuVarZzf.zzk());
            }
            ResultKt.throwOnFailure(obj);
            zzhkVar = this.zzc;
            zzba zzbaVar2 = this.zzd;
            zzbo zzboVar = zzbaVar2.zza;
            String str = zzbaVar2.zzd;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = new zzhg(new zzbb(zzboVar, str, null));
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhg) obj).zza(zzhkVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzba zzbaVar3 = this.zzd;
            zzyu zzyuVarZzf2 = zzyx.zzf();
            zzyv zzyvVarZzf2 = zzyw.zzf();
            zzyvVarZzf2.zzw((String) obj);
            zzyuVarZzf2.zzf((zzyw) zzyvVarZzf2.zzk());
            return zzas.zzb(zzbaVar3, (zzyx) zzyuVarZzf2.zzk());
        } catch (Exception e) {
            throw new zzcg(zzce.zzb, zzcd.zzaa, e.getMessage(), e);
        }
    }
}
