package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzin extends SuspendLambda implements Function2 {
    final /* synthetic */ Exception zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ zzip zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzin(Exception exc, zziz zzizVar, zzip zzipVar, Continuation continuation) {
        super(2, continuation);
        this.zza = exc;
        this.zzb = zzizVar;
        this.zzc = zzipVar;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzin zzinVar = new zzin(this.zza, this.zzb, this.zzc, continuation);
        zzinVar.zzd = obj;
        return zzinVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        zzys zzysVarZza;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        p0 p0Var = (p0) this.zzd;
        Exception exc = this.zza;
        if (exc instanceof zzdm) {
            zzysVarZza = ((zzdm) exc).zza();
            zzysVarZza.zze(this.zzb.zza());
        } else {
            zziz zzizVar = this.zzb;
            zzys zzysVarZzf = zzyt.zzf();
            zzysVarZzf.zze(zzizVar.zza());
            zzysVarZzf.zzr(2);
            zzysVarZzf.zzq(2);
            zzysVarZza = zzysVarZzf;
        }
        zzyt zzytVar = (zzyt) zzysVarZza.zzk();
        zzytVar.zzl();
        zzytVar.zzk();
        Reflection.getOrCreateKotlinClass(exc.getClass()).getSimpleName();
        exc.getMessage();
        zziz zzizVar2 = this.zzb;
        zzcs zzcsVarZzb = zzizVar2.zzb();
        zzcs zzcsVar = zzizVar2.zza;
        if (zzcsVar == null) {
            zzcsVar = null;
        }
        zzww zzwwVarZza = zzhd.zza(zzcsVarZzb, zzcsVar);
        String strZzd = zzizVar2.zzd();
        if (strZzd.length() == 0) {
            strZzd = "recaptcha.m.Main.rge";
        }
        if (q0.i(p0Var)) {
            zzip zzipVar = this.zzc;
            zzpp zzppVarZzh = zzpp.zzh();
            byte[] bArrZzd = zzytVar.zzd();
            String strZzi = zzppVarZzh.zzi(bArrZzd, 0, bArrZzd.length);
            zzpp zzppVarZzh2 = zzpp.zzh();
            byte[] bArrZzd2 = zzwwVarZza.zzd();
            zzipVar.zzb.zzd().zzb(strZzd, (String[]) Arrays.copyOf(new String[]{strZzi, zzppVarZzh2.zzi(bArrZzd2, 0, bArrZzd2.length)}, 2));
        }
        return Unit.INSTANCE;
    }
}
