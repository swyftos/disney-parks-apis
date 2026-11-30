package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzeo extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzeo(zzeq zzeqVar, long j, RecaptchaAction recaptchaAction, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeqVar;
        this.zzc = j;
        this.zzd = recaptchaAction;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzeo zzeoVar = new zzeo(this.zzb, this.zzc, this.zzd, continuation);
        zzeoVar.zze = obj;
        return zzeoVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzgr) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005c A[Catch: Exception -> 0x006c, zzcg -> 0x0080, TryCatch #2 {zzcg -> 0x0080, Exception -> 0x006c, blocks: (B:5:0x000b, B:16:0x0053, B:19:0x005c, B:20:0x006a, B:8:0x0013, B:13:0x0040, B:11:0x0020), top: B:28:0x0007 }] */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        zzeo zzeoVar;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i != 0) {
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzgrVar = (zzgr) this.zze;
                    ResultKt.throwOnFailure(obj);
                    zzeoVar = this;
                }
                str = (String) obj;
                if (str.length() != 0) {
                    return str;
                }
                throw new zzcg(zzce.zzb, zzcd.zzaW, null, null, 12, null);
            }
            ResultKt.throwOnFailure(obj);
            zzgrVar = (zzgr) this.zze;
            zzeq zzeqVar = this.zzb;
            long j = this.zzc;
            RecaptchaAction recaptchaAction = this.zzd;
            zzeq.zzd(zzeqVar, j, recaptchaAction);
            zzdw zzdwVar = zzeqVar.zzb;
            String strZzb = zzgrVar.zza().zzb();
            this.zze = zzgrVar;
            this.zza = 1;
            zzeoVar = this;
            obj = zzdwVar.zza(strZzb, recaptchaAction, j, zzeoVar);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            zzeoVar.zze = null;
            zzeoVar.zza = 2;
            obj = ((zzhg) obj).zza(zzgrVar.zza(), zzeoVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = (String) obj;
            if (str.length() != 0) {
                return str;
            }
            throw new zzcg(zzce.zzb, zzcd.zzaW, null, null, 12, null);
        } catch (zzcg e) {
            throw e;
        } catch (Exception e2) {
            throw new zzcg(zzce.zzb, zzcd.zzX, e2.getMessage(), null, 8, null);
        }
    }
}
