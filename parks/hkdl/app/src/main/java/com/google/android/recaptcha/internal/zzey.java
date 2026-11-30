package com.google.android.recaptcha.internal;

import android.app.Application;
import android.os.Build;
import com.google.android.recaptcha.RecaptchaException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzey extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzhk zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzey(zzfp zzfpVar, zzhk zzhkVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfpVar;
        this.zzc = zzhkVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzey(this.zzb, this.zzc, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws RecaptchaException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzfp zzfpVar = this.zzb;
        String str = zzfpVar.zza;
        String packageName = zzfpVar.zzs().getPackageName();
        String strZza = this.zzc.zza().zza();
        zzci zzciVarZze = zzfp.zze(zzfpVar);
        zzda zzdaVarZzh = zzfp.zzh(zzfpVar);
        Application applicationZzs = zzfpVar.zzs();
        int i2 = Build.VERSION.SDK_INT;
        String strZza2 = zzciVarZze.zza();
        zzzc zzzcVarZzf = zzzd.zzf();
        zzzcVarZzf.zzw(str);
        zzzcVarZzf.zzt(packageName);
        zzzcVarZzf.zzx(zzdaVarZzh.zzd(applicationZzs));
        zzzcVarZzf.zzu("18.7.1");
        zzzcVarZzf.zzv(strZza);
        zzzcVarZzf.zzs(String.valueOf(i2));
        zzzcVarZzf.zzr(strZza2);
        zzzcVarZzf.zzf(zzdaVarZzh.zzb(applicationZzs));
        zzzcVarZzf.zzq(zzdaVarZzh.zzc(applicationZzs));
        zzzcVarZzf.zze(zzdaVarZzh.zza(applicationZzs));
        zzzd zzzdVar = (zzzd) zzzcVarZzf.zzk();
        zzzd zzzdVarZza = zzfp.zzb(zzfpVar).zza();
        zzzc zzzcVar = (zzzc) zzzdVar.zzr();
        zzzcVar.zzh(zzzdVarZza);
        zzzd zzzdVar2 = (zzzd) zzzcVar.zzk();
        zzht zzhtVarZzi = zzfp.zzi(zzfpVar);
        String strZzb = zzfp.zzg(zzfpVar).zzb();
        this.zza = 1;
        Object objZzc = zzhtVarZzi.zzc(strZzb, zzzdVar2, this);
        return objZzc == coroutine_suspended ? coroutine_suspended : objZzc;
    }
}
