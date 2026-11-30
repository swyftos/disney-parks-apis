package com.google.android.recaptcha.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
final class zzao extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzao(zzar zzarVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzarVar;
        this.zzc = str;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        zzao zzaoVar = new zzao(this.zzb, this.zzc, continuation);
        zzaoVar.zzd = obj;
        return zzaoVar;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return create((zzhk) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        if (r8 != r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r8 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zzhk zzhkVar = (zzhk) this.zzd;
                zzar zzarVar = this.zzb;
                int iZza = zzarVar.zza();
                zzan zzanVar = new zzan(zzarVar, this.zzc, null);
                this.zza = 1;
                obj = new zzhf(37, zzanVar, Boxing.boxInt(iZza)).zza(zzhkVar, this);
            } else {
                if (i != 1) {
                    ResultKt.throwOnFailure(obj);
                    return (zzat) obj;
                }
                ResultKt.throwOnFailure(obj);
            }
            return (zzat) obj;
        } catch (Exception e) {
            zzar zzarVar2 = this.zzb;
            this.zza = 2;
            obj = zzarVar2.zzg(e, this);
        }
    }
}
