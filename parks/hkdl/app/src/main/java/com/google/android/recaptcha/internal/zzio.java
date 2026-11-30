package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzio extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zziz zzd;
    final /* synthetic */ zzip zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzio(zziz zzizVar, zzip zzipVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzizVar;
        this.zze = zzipVar;
        this.zzf = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new zzio(this.zzd, this.zze, this.zzf, continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        if (r1.zzh(r7, r2, r6) == r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzzq zzzqVar;
        zzmf zzmfVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        try {
            if (i != 0) {
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    zzmfVar = (zzmf) this.zzb;
                    zzzqVar = (zzzq) this.zza;
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            zziz zzizVar = this.zzd;
            zzizVar.zza = new zzcs();
            zzzq zzzqVarZzi = zzzq.zzi(zzpp.zzh().zzj(this.zzf));
            zzzqVarZzi.zzf();
            zzip zzipVar = this.zze;
            zzzo zzzoVarZza = zzipVar.zzc.zza(zzzqVarZzi);
            zzmf zzmfVarZzb = zzmf.zzb();
            List listZzi = zzzoVarZza.zzi();
            this.zza = zzzqVarZzi;
            this.zzb = zzmfVarZzb;
            this.zzc = 1;
            if (zzipVar.zzg(listZzi, zzizVar, this) != coroutine_suspended) {
                zzzqVar = zzzqVarZzi;
                zzmfVar = zzmfVarZzb;
            }
            return coroutine_suspended;
            zzmfVar.zzf();
            Boxing.boxLong(zzmfVar.zza(TimeUnit.MICROSECONDS));
            zzzqVar.zzf();
        } catch (Exception e) {
            zzip zzipVar2 = this.zze;
            zziz zzizVar2 = this.zzd;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
        }
        return Unit.INSTANCE;
    }
}
